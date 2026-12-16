package com.springflow.customers.repo;

import com.springflow.customers.entity.Customer;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository
        extends JpaRepository<Customer, Long> {
    @EntityGraph(attributePaths = {"addresses"})
    List<Customer> findAll();

    @EntityGraph(attributePaths = {
            "addresses",
            "addresses.state",
            "addresses.country"
    })
    List<Customer> findByCustomerNameContainingIgnoreCase(String name);
}