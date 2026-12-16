package com.springflow.security.filter;

import com.springflow.security.constant.SecurityConstant;
import com.springflow.security.entity.User;
import com.springflow.security.repo.UserRepo;
import com.springflow.security.util.JWTUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@RequiredArgsConstructor
public class JwtTokenValidatorFilter extends OncePerRequestFilter {

    @Qualifier("publicPaths")
    private final List<String> pathConfig;

    private final JWTUtil jwtUtil;

    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    private final UserRepo userRepo;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        // 1. No Authorization header: Continue to other authentication filters
        if (!StringUtils.hasText(authHeader)) {
            filterChain.doFilter(request, response);
            return;
        }

        // 2. Validate Bearer token prefix
        if (!StringUtils.startsWithIgnoreCase(authHeader.trim(), SecurityConstant.TOKEN_PREFIX)) {

            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid Authorization header");
//            throw new BadCredentialsException("Invalid Authorization header");
            return;
        }

        // 3. Extract JWT token
        String jwt = authHeader.trim().substring(SecurityConstant.TOKEN_PREFIX.length()).trim();

        if (!StringUtils.hasText(jwt)) {
          //  throw new BadCredentialsException("Invalid JWT subject");
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "JWT token is empty");
            return;
        }

        // 4. Do not overwrite an existing authentication
        if (SecurityContextHolder.getContext().getAuthentication() != null) {
//            throw new BadCredentialsException("Multiple authentication mechanisms are not allowed");
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Multiple authentication mechanisms are not allowed");
            return;
        }

        try {

            // 5. Validate JWT signature and expiration
            if (jwtUtil.isTokenExpiredWithToken(jwt)) {
                throw new BadCredentialsException("JWT token is expired or invalid");
            }

            // 6. Extract username from JWT subject
            String username = jwtUtil.getSubjectNameToken(jwt);

            System.out.println("username: "+ username);
            if (!StringUtils.hasText(username)) {
                throw new BadCredentialsException("Invalid JWT subject");
            }

            User user = userRepo.readUserById(Long.valueOf(username))
                    .orElseThrow(() -> new UsernameNotFoundException(
                            "User details not found for the user: " + username)
                    );
            List<SimpleGrantedAuthority> authorities = List.of(
                    new SimpleGrantedAuthority(user.getRole().getName())
            );
            System.out.println("authorities: "+ authorities);
            // 7. Create authenticated user
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(user, null, authorities);
//            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username, null, authorities);

            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

            // 8. Set SecurityContext
            SecurityContextHolder.getContext().setAuthentication(authentication);

        } catch (Exception exception) {

            exception.printStackTrace();
            SecurityContextHolder.clearContext();

            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid or expired JWT token");

            return;
        }

        // 9. Continue filter chain OUTSIDE the try-catch
        filterChain.doFilter(request, response);
    }

    // Skip public endpoints
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        return pathConfig.stream().anyMatch(publicPath -> pathMatcher.match(publicPath, path));
    }
}
