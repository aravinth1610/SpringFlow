package com.springflow.customers.entity;

import com.springflow.unicore.shared.AuditEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "code")
@Getter
@Setter
public class Code extends AuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codeId;

    @Column(nullable = false, unique = true)
    private String code;

    private String codeName;

    private String codeDescription;

    private String codeType; // STATE or COUNTRY

    // Parent country for a state
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_code_id")
    private Code parentCode;
}