package com.springflow.security.filter;

import com.springflow.security.clientAuthenticator.ClientAuthenticationToken;
import com.springflow.security.util.JWTUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@RequiredArgsConstructor
public class ClientAuthenticationFilter extends OncePerRequestFilter {

    private final AuthenticationManager authenticationManager;

    @Qualifier("publicPaths")
    private final List<String> pathConfig;

    private final JWTUtil jwtUtil;

    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String clientId = request.getHeader("X-CLIENT-ID");
        String clientSecret = request.getHeader("X-CLIENT-SECRET");

        // No client credentials: continue with other authentication mechanisms
        if (clientId == null && clientSecret == null) {
            filterChain.doFilter(request, response);
            return;
        }

        // Partial credentials are invalid
        if (clientId == null || clientId.isBlank() || clientSecret == null || clientSecret.isBlank()) {

            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Client ID or Client Secret is missing");
            return;
        }

        try {

            ClientAuthenticationToken authRequest = new ClientAuthenticationToken(clientId, clientSecret);

            authRequest.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

            Authentication authentication = authenticationManager.authenticate(authRequest);

            SecurityContextHolder.getContext().setAuthentication(authentication);

            authentication.getCredentials();

        } catch (Exception exception) {

            SecurityContextHolder.clearContext();

            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid client credentials");

            return;
        }

        filterChain.doFilter(request, response);
    }

    // Skip public endpoints
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        return pathConfig.stream().anyMatch(publicPath -> pathMatcher.match(publicPath, path));
    }

}
