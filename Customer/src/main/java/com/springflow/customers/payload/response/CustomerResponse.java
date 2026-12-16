package com.springflow.customers.payload.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CustomerResponse {

    private Long customerId;
    private String customerName;
    private String email;
    private String mobile;

    private List<AddressResponse> addresses;
}
