package com.springflow.security.service;

import com.springflow.security.entity.Role;
import com.springflow.security.payload.request.RoleRequest;
import com.springflow.security.payload.response.RoleResponse;
import com.springflow.security.repo.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleService {

    private final RoleRepository roleRepository;

    // CREATE ROLE
    @CacheEvict(cacheNames = "roles", allEntries = true)
    public RoleResponse createRole(RoleRequest request) {

        String roleName = request.name().trim().toUpperCase();

        if (roleRepository.existsByNameIgnoreCase(roleName)) {
            throw new IllegalArgumentException("Role already exists");
        }

        Role role = new Role();
        role.setName(roleName);

        return toResponse(roleRepository.save(role));
    }


    // UPDATE ROLE
    @CacheEvict(cacheNames = "roles", allEntries = true)
    public RoleResponse updateRole(Long id, RoleRequest request) {

        Role role = roleRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Role not found"));

        String roleName = request.name().trim().toUpperCase();

        if (roleRepository.existsByNameIgnoreCaseAndIdNot(roleName, id)) {
            throw new IllegalArgumentException("Role already exists");
        }

        role.setName(roleName);

        return toResponse(roleRepository.save(role));
    }


    // GET ALL ROLES
    @Transactional(readOnly = true)
    @Cacheable(cacheNames = "roles", key = "'all'")
    public List<RoleResponse> getAllRoles() {

        return roleRepository.findAll().stream().map(this::toResponse).toList();
    }


    // GET ROLE BY ID
    @Transactional(readOnly = true)
    @Cacheable(cacheNames = "roles", key = "'id:' + #id")
    public RoleResponse getRoleById(Long id) {

        Role role = roleRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Role not found"));

        return toResponse(role);
    }


    // GET ROLE BY NAME
    @Transactional(readOnly = true)
    @Cacheable(cacheNames = "roles", key = "'name:' + #name.toUpperCase()")
    public RoleResponse getRoleByName(String name) {

        Role role = roleRepository.findByNameIgnoreCase(name.trim()).orElseThrow(() -> new IllegalArgumentException("Role not found"));

        return toResponse(role);
    }


    // DELETE ROLE
    @CacheEvict(cacheNames = "roles", allEntries = true)
    public void deleteRole(Long id) {

        Role role = roleRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Role not found"));

        if (!role.getUsers().isEmpty()) {
            throw new IllegalArgumentException("Cannot delete role because users are assigned");
        }

        roleRepository.delete(role);
    }


    // MANUAL CACHE REFRESH
    @Transactional(readOnly = true)
    @CachePut(cacheNames = "roles", key = "'all'")
    public List<RoleResponse> refreshRoleCache() {

        return roleRepository.findAll().stream().map(this::toResponse).toList();
    }


    // ENTITY TO RESPONSE
    private RoleResponse toResponse(Role role) {

        return new RoleResponse(role.getId(), role.getName());
    }
}