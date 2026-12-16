package com.springflow.customers.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CustomerRequest(
        @NotBlank(message = "Name can't be empty")
        @Size(min = 2, max = 30, message = "Message must be between 2 to 30 characters")
        String name,

        @NotBlank(message = "Email can't be empty")
        String email,

        @NotBlank(message = "Mobile can't be empty")
        @Size(min = 1, max = 10, message = "Mobile must be between 1 to 10 numbers")
        String mobile,

      //  @NotBlank(message = "Addresses can't be empty")
        List<AddressRequest> addresses
) {}