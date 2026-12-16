package com.springflow.unicore.exceptionHandler.customeException;

import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
public class AccessDeniedException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final Map<String, List<String>> errors;

    public AccessDeniedException() {
        super();
        this.errors = Map.of();
    }

    public AccessDeniedException(String message) {
        super(message);
        this.errors = Map.of();
    }

    public AccessDeniedException(String message, Map<String, List<String>> errors) {
        super(message);
        this.errors = errors != null ? errors : Map.of();
    }
}
