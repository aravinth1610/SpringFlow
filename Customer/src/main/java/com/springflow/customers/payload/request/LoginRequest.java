package com.springflow.customers.payload.request;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(@NotBlank(message = "Name can't be empty") String username,
                           //@Size(min = 8, max = 72, message = "Password must be between 8 and 72 characters")
String password) {
}
