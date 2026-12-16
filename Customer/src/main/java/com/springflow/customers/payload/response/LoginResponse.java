package com.springflow.customers.payload.response;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class LoginResponse{

    private Long id;
    private String name;
    private String email;
    private String mobileNumber;
    private String role;

}
