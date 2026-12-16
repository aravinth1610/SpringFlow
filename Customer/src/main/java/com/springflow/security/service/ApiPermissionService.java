package com.springflow.security.service;

import com.springflow.security.entity.ApiPermission;
import com.springflow.security.entity.Role;
import com.springflow.security.payload.request.ApiPermissionRequest;
import com.springflow.security.payload.response.ApiPermissionResponse;
import com.springflow.security.payload.response.RoleResponse;
import com.springflow.security.repo.ApiPermissionRepository;
import com.springflow.security.repo.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ApiPermissionService {

    private final ApiPermissionRepository apiPermissionRepository;

    private final RoleRepository roleRepository;

    @Transactional(readOnly = true)
    public List<ApiPermission> getActivePermissionsDomain() {
        return apiPermissionRepository.findAllByActiveTrue();
    }

    public ApiPermissionResponse create(ApiPermissionRequest request) {

        ApiPermission permission = new ApiPermission();

        mapRequest(permission, request);

        return mapResponse(apiPermissionRepository.save(permission));
    }

    // UPDATE API PERMISSION
    public ApiPermissionResponse update(Long id, ApiPermissionRequest request) {

        ApiPermission permission = apiPermissionRepository.findWithRolesById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "API permission not found: " + id));

        mapRequest(permission, request);

        return mapResponse(apiPermissionRepository.save(permission));
    }

    // GET ALL API PERMISSIONS
    @Transactional(readOnly = true)
    public List<ApiPermissionResponse> getAll() {

        return apiPermissionRepository.findAllByOrderByIdDesc().stream().map(this::mapResponse).toList();
    }

    // GET ACTIVE API PERMISSIONS
    @Transactional(readOnly = true)
    public List<ApiPermissionResponse> getActivePermissions() {

        return apiPermissionRepository.findAllByActiveTrue().stream().map(this::mapResponse).toList();
    }

    // GET API PERMISSION BY ID
    @Transactional(readOnly = true)
    public ApiPermissionResponse getById(Long id) {

        ApiPermission permission = apiPermissionRepository.findWithRolesById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "API permission not found: " + id));

        return mapResponse(permission);
    }

    // GET PERMISSIONS BY MODULE
    @Transactional(readOnly = true)
    public List<ApiPermissionResponse> getByModule(String module) {

        return apiPermissionRepository.findAllByModuleIgnoreCase(module).stream().map(this::mapResponse).toList();
    }

    // ENABLE / DISABLE API PERMISSION
    public ApiPermissionResponse changeStatus(Long id, boolean active) {

        ApiPermission permission = apiPermissionRepository.findWithRolesById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "API permission not found: " + id));

        permission.setActive(active);

        return mapResponse(apiPermissionRepository.save(permission));
    }

    // GET ALL AVAILABLE ROLES
    @Transactional(readOnly = true)
    public List<RoleResponse> getAllRoles() {

        return roleRepository.findAll().stream().map(role -> new RoleResponse(role.getId(), role.getName())).toList();
    }

    // MAP REQUEST TO ENTITY
    private void mapRequest(ApiPermission permission, ApiPermissionRequest request) {

        if (!request.apiEndpoint().startsWith("/")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "API endpoint must start with /");
        }

        Set<String> methods = request.permissions().stream().map(method -> method.trim().toUpperCase(Locale.ROOT)).collect(Collectors.toSet());

        // Validate HTTP methods
        methods.forEach(method -> {
            try {
                HttpMethod.valueOf(method);
            } catch (IllegalArgumentException exception) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid HTTP method: " + method);
            }
        });

        List<Role> roles = roleRepository.findAllById(request.roleIds()).stream().toList();

        if (roles.size() != request.roleIds().size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "One or more role IDs are invalid");
        }

        permission.setModule(request.module().trim());
        permission.setApiEndpoint(request.apiEndpoint().trim());
        permission.setPermission(String.join(",", methods));
        permission.setRoles(Set.copyOf(roles));

        if (request.active() != null) {
            permission.setActive(request.active());
        }
    }

    // MAP ENTITY TO RESPONSE
    private ApiPermissionResponse mapResponse(ApiPermission permission) {

        List<String> methods = List.of(permission.getPermission().split(","));

        List<RoleResponse> roles = permission.getRoles().stream().map(role -> new RoleResponse(role.getId(), role.getName())).toList();

        return new ApiPermissionResponse(permission.getId(), permission.getModule(), permission.getApiEndpoint(), methods, permission.isActive(), roles);
    }
}