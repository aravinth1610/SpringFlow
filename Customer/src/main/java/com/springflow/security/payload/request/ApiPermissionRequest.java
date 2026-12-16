package com.springflow.security.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record ApiPermissionRequest(

        @NotBlank(message = "Module is required")
        String module,

        @NotBlank(message = "API endpoint is required")
        String apiEndpoint,

        @NotEmpty(message = "At least one HTTP method is required")
        Set<@NotBlank String> permissions,

        @NotEmpty(message = "At least one role is required")
        Set<@NotNull Long> roleIds,

        Boolean active

) {
}