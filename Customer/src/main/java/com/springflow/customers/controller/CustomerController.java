package com.springflow.customers.controller;

import com.springflow.customers.entity.Customer;
import com.springflow.customers.payload.request.CustomerRequest;
import com.springflow.customers.payload.response.CustomerResponse;
import com.springflow.customers.service.CustomerService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping(version = "1.0")
    public ResponseEntity<Customer> saveCustomer(@RequestBody @Valid CustomerRequest request) {

        Customer customer = customerService.saveCustomer(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(customer);
    }

    @GetMapping(version = "1.0")
    public ResponseEntity<List<CustomerResponse>> getCustomers() {
        return ResponseEntity.status(HttpStatus.OK).body(customerService.getCustomers());
    }

    @GetMapping(value = "/search", version = "1.0")
    public ResponseEntity<List<CustomerResponse>> getCustomersByName(@RequestParam @Validated @NotBlank(message = "Name can't be empty") String name) {

        return ResponseEntity.ok(customerService.getCustomersByName(name));
    }

}
