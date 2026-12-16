package com.springflow.customers.entity;

import com.springflow.unicore.shared.AuditEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "address")
@Getter
@Setter
public class Address extends AuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;

    private String addressLine1;

    private String addressLine2;

    private String city;

    private String pincode;

    // Many addresses belong to one customer
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // State is stored as Code relationship
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "state_id")
    private Code state;

    // Country is stored as Code relationship
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id")
    private Code country;
}