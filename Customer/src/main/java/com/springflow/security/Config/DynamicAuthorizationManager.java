package com.springflow.security.Config;

import com.springflow.security.entity.Role;
import com.springflow.security.service.ApiPermissionService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.AuthorizationManager;
import org.springframework.security.authorization.AuthorizationResult;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import java.util.Arrays;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class DynamicAuthorizationManager implements AuthorizationManager<RequestAuthorizationContext> {

    private final ApiPermissionService apiPermissionService;

    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    @Override
    public @Nullable AuthorizationResult authorize(Supplier<? extends @Nullable Authentication> authentication, RequestAuthorizationContext context) {

        var request = context.getRequest();

        String requestUri = request.getServletPath();
        String requestMethod = request.getMethod();

        Authentication auth = authentication.get();

        // Authentication validation
        if (auth == null || !auth.isAuthenticated()) {
            return new AuthorizationDecision(false);
        }

        try {

            return apiPermissionService.getActivePermissionsDomain().stream()

                    // Match API endpoint
                    .filter(permission -> {
                        System.out.println("permission: "+ permission+" match: "+ pathMatcher.match(permission.getApiEndpoint(), requestUri)+" requestUri: "+requestUri);
                        return pathMatcher.match(permission.getApiEndpoint(), requestUri);
                    })

                    // Match HTTP method
                    .filter(permission -> {
                        System.out.println("permission: "+ permission.getPermission()+" getper: "+Arrays.stream(permission.getPermission().split(",")).map(String::trim).anyMatch(method -> method.equalsIgnoreCase(requestMethod)));
                        return Arrays.stream(permission.getPermission().split(",")).map(String::trim).anyMatch(method -> method.equalsIgnoreCase(requestMethod));
                    })

                    .findFirst()

                    // Role validation
                    .map(permission -> {

                        Set<String> allowedRoles = permission.getRoles().stream().map(Role::getName).collect(Collectors.toSet());
                        System.out.println("allowedRoles: "+ allowedRoles);
                        boolean hasRole = auth.getAuthorities().stream().anyMatch(authority -> allowedRoles.contains(authority.getAuthority()));

                        System.out.println("allo: "+(!allowedRoles.isEmpty() && hasRole));
                        return new AuthorizationDecision(!allowedRoles.isEmpty() && hasRole);
                    })

                    // No matching permission = deny
                    .orElse(new AuthorizationDecision(false));

        } catch (Exception exception) {
            exception.printStackTrace();
            // Fail closed
            return new AuthorizationDecision(false);
        }
    }
}