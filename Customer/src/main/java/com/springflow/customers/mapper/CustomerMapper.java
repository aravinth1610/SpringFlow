package com.springflow.customers.mapper;

import com.springflow.customers.entity.Address;
import com.springflow.customers.entity.Customer;
import com.springflow.customers.payload.response.AddressResponse;
import com.springflow.customers.payload.response.CustomerResponse;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public CustomerResponse toResponse(Customer customer) {

        CustomerResponse response = new CustomerResponse();

        response.setCustomerId(customer.getCustomerId());
        response.setCustomerName(customer.getCustomerName());
        response.setEmail(customer.getEmail());
        response.setMobile(customer.getMobile());

        response.setAddresses(
                customer.getAddresses()
                        .stream()
                        .map(this::toAddressResponse)
                        .toList()
        );

        return response;
    }

    private AddressResponse toAddressResponse(Address address) {

        AddressResponse response = new AddressResponse();

        response.setAddressId(address.getAddressId());
        response.setAddressLine1(address.getAddressLine1());
        response.setAddressLine2(address.getAddressLine2());
        response.setCity(address.getCity());
        response.setPincode(address.getPincode());

        if (address.getState() != null) {
            response.setStateCode(address.getState().getCode());
            response.setStateName(address.getState().getCodeName());
        }

        if (address.getCountry() != null) {
            response.setCountryCode(address.getCountry().getCode());
            response.setCountryName(address.getCountry().getCodeName());
        }

        return response;
    }
}