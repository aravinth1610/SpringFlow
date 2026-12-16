package com.springflow.security.repo;

import com.springflow.security.entity.ApiPermission;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ApiPermissionRepository extends JpaRepository<ApiPermission, Long> {

    @EntityGraph(attributePaths = "roles")
    List<ApiPermission> findAllByOrderByIdDesc();

    @EntityGraph(attributePaths = "roles")
    Optional<ApiPermission> findWithRolesById(Long id);

    @EntityGraph(attributePaths = "roles")
    List<ApiPermission> findAllByActiveTrue();

    @EntityGraph(attributePaths = "roles")
    List<ApiPermission> findAllByModuleIgnoreCase(String module);
}