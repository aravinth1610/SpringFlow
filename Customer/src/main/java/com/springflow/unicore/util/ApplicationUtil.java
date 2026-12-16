package com.springflow.unicore.util;

import com.springflow.security.entity.User;
import com.springflow.unicore.constant.ApplicationConstants;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class ApplicationUtil {

    public static String getLoggedInUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null ||
                !authentication.isAuthenticated() ||
                "anonymousUser".equals(authentication.getPrincipal())) {

            return ApplicationConstants.SYSTEM;
        }

        Object principal = authentication.getPrincipal();

        if (principal instanceof User user) {
            return user.getName();
        }

        return principal.toString();
    }
}