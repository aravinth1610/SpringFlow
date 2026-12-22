package com.springflow.security.controller;

import com.springflow.security.payload.request.RoleRequest;
import com.springflow.security.payload.response.RoleResponse;
import com.springflow.security.service.RoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/security/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @PostMapping("/cache/refresh")
    public ResponseEntity<List<RoleResponse>> refreshRoleCache() {
        return ResponseEntity.ok(roleService.refreshRoleCache());
    }

    // CREATE
    @PostMapping
    public ResponseEntity<RoleResponse> createRole(@Valid @RequestBody RoleRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED).body(roleService.createRole(request));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<RoleResponse> updateRole(@PathVariable Long id, @Valid @RequestBody RoleRequest request) {

        return ResponseEntity.ok(roleService.updateRole(id, request));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<RoleResponse>> getAllRoles() {

        return ResponseEntity.ok(roleService.getAllRoles());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<RoleResponse> getRoleById(@PathVariable Long id) {

        return ResponseEntity.ok(roleService.getRoleById(id));
    }

    // GET BY NAME
    @GetMapping("/name/{name}")
    public ResponseEntity<RoleResponse> getRoleByName(@PathVariable String name) {

        return ResponseEntity.ok(roleService.getRoleByName(name));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {

        roleService.deleteRole(id);

        return ResponseEntity.noContent().build();
    }
}