package com.springflow.security.payload.response;

import java.util.List;

public record ApiPermissionResponse(

        Long id,
        String module,
        String apiEndpoint,
        List<String> permissions,
        boolean active,
        List<RoleResponse> roles

) {
}