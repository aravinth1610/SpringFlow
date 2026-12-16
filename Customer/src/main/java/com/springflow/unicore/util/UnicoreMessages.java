package com.springflow.unicore.util;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum UnicoreMessages {

    UNAUTHORIZED("Authentication required. Please provide valid credentials."),

    ACCESS_DENIED("You do not have permission to access this resource."),

    INVALID_CREDENTIALS("Invalid username or password."),

    INVALID_TOKEN("Invalid or expired authentication token."),

    ACCOUNT_DISABLED("Your account is disabled. Please contact the administrator.");

    private final String message;
}
