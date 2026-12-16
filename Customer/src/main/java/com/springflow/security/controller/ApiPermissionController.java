package com.springflow.security.controller;


import com.springflow.security.payload.request.ApiPermissionRequest;
import com.springflow.security.payload.response.ApiPermissionResponse;
import com.springflow.security.payload.response.RoleResponse;
import com.springflow.security.service.ApiPermissionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/security/permissions")
@RequiredArgsConstructor
public class ApiPermissionController {

    private final ApiPermissionService apiPermissionService;

    // ADD API PERMISSION
    @PostMapping
    public ResponseEntity<com.springflow.security.payload.response.ApiPermissionResponse> create(@Valid @RequestBody ApiPermissionRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED).body(apiPermissionService.create(request));
    }

    // UPDATE API PERMISSION
    @PutMapping("/{id}")
    public ResponseEntity<ApiPermissionResponse> update(@PathVariable Long id, @Valid @RequestBody ApiPermissionRequest request) {

        return ResponseEntity.ok(apiPermissionService.update(id, request));
    }

    // GET ALL API PERMISSIONS
    @GetMapping
    public ResponseEntity<List<ApiPermissionResponse>> getAll() {

        return ResponseEntity.ok(apiPermissionService.getAll());
    }

    // GET ACTIVE API PERMISSIONS
    @GetMapping("/active")
    public ResponseEntity<List<ApiPermissionResponse>> getActive() {

        return ResponseEntity.ok(apiPermissionService.getActivePermissions());
    }

    // GET API PERMISSION BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiPermissionResponse> getById(@PathVariable Long id) {

        return ResponseEntity.ok(apiPermissionService.getById(id));
    }

    // GET PERMISSIONS BY MODULE
    @GetMapping("/module/{module}")
    public ResponseEntity<List<ApiPermissionResponse>> getByModule(@PathVariable String module) {

        return ResponseEntity.ok(apiPermissionService.getByModule(module));
    }

    // ENABLE / DISABLE API PERMISSION
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiPermissionResponse> changeStatus(@PathVariable Long id, @RequestParam boolean active) {

        return ResponseEntity.ok(apiPermissionService.changeStatus(id, active));
    }

    // GET ALL ROLES
    @GetMapping("/roles")
    public ResponseEntity<List<RoleResponse>> getRoles() {

        return ResponseEntity.ok(apiPermissionService.getAllRoles());
    }
}