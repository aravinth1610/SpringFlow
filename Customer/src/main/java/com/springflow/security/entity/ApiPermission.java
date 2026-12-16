package com.springflow.security.entity;

import com.springflow.unicore.shared.AuditEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "api_permissions", indexes = {@Index(name = "idx_api_permission_active", columnList = "active")})
@Getter
@Setter
@ToString
public class ApiPermission extends AuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "module", nullable = false, length = 100)
    private String module;

    @Column(name = "api_endpoint", nullable = false, length = 255)
    private String apiEndpoint;

    // Example: GET,POST,PUT,DELETE
    @Column(name = "permission", nullable = false, length = 100)
    private String permission;

    @Column(name = "active", nullable = false)
    private boolean active = true;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "api_permission_roles", joinColumns = @JoinColumn(name = "api_permission_id"), inverseJoinColumns = @JoinColumn(name = "role_id"), uniqueConstraints = @UniqueConstraint(columnNames = {"api_permission_id", "role_id"}))
    private Set<Role> roles = new HashSet<>();
}