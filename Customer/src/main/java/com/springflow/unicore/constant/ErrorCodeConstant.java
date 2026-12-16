package com.springflow.unicore.constant;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum ErrorCodeConstant {

    INTERNAL_SERVER_ERROR("AUT5x0SE", "SERVER_ERROR");


    private final String code;

    private final String type;
}
