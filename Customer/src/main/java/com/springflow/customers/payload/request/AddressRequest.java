package com.springflow.customers.payload.request;

import jakarta.validation.constraints.NotBlank;
public record AddressRequest(
        @NotBlank(message = "AddressLine1 can't be empty")
        String addressLine1,
        String addressLine2,
        String city,
        String state,
        String country,
        @NotBlank(message = "Pincode can't be empty")
        String pincode
) {}
