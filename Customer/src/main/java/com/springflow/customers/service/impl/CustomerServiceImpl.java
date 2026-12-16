package com.springflow.customers.service.impl;

import com.springflow.customers.entity.Address;
import com.springflow.customers.entity.Customer;
import com.springflow.customers.mapper.AddressMapper;
import com.springflow.customers.mapper.CustomerMapper;
import com.springflow.customers.payload.request.AddressRequest;
import com.springflow.customers.payload.request.CustomerRequest;
import com.springflow.customers.payload.response.CustomerResponse;
import com.springflow.customers.repo.CustomerRepository;
import com.springflow.customers.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    private final AddressMapper addressMapper;
    private final CustomerMapper customerMapper;

    @Override
    public Customer saveCustomer(CustomerRequest request) {

        Customer customer = new Customer();

        customer.setCustomerName(request.name());
        customer.setEmail(request.email());
        customer.setMobile(request.mobile());

        if (request.addresses() != null) {

            for (AddressRequest addressRequest : request.addresses()) {

                Address address = addressMapper.toEntity(addressRequest);

                customer.addAddress(address);
            }
        }

        return customerRepository.save(customer);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerResponse> getCustomers() {

        return customerRepository.findAll()
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerResponse> getCustomersByName(String name) {

        return customerRepository
                .findByCustomerNameContainingIgnoreCase(name)
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }

}