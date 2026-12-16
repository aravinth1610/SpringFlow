package com.springflow.customers.service;

import com.springflow.customers.entity.Customer;
import com.springflow.customers.payload.request.CustomerRequest;
import com.springflow.customers.payload.response.CustomerResponse;

import java.util.List;

public interface CustomerService {

    Customer saveCustomer(CustomerRequest request);

    List<CustomerResponse> getCustomers();

    List<CustomerResponse> getCustomersByName(String name);
}