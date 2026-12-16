package com.springflow.unicore.exceptionHandler.customeException;

import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
public class APIException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final Map<String, List<String>> errors;

    public APIException() {
        super();
        this.errors = Map.of();
    }

    public APIException(String message) {
        super(message);
        this.errors = Map.of();
    }

    public APIException(String message, Map<String, List<String>> errors) {
        super(message);
        this.errors = errors != null ? errors : Map.of();
    }
}
