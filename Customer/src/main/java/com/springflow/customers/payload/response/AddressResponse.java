package com.springflow.customers.payload.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressResponse {

    private Long addressId;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String pincode;

    private String stateCode;
    private String stateName;

    private String countryCode;
    private String countryName;
}