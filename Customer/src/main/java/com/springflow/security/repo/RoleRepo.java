package com.springflow.security.repo;

import com.springflow.security.entity.Role;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepo  extends JpaRepository<Role,Long> {

    @Cacheable("roles")
    Optional<Role> findRoleByName(String name);
}
