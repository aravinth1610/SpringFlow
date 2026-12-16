package com.springflow.validation;

import com.springflow.customers.payload.request.LoginRequest;
import com.springflow.security.repo.UserRepo;
import com.springflow.unicore.exceptionHandler.customeException.APIException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.security.authentication.password.CompromisedPasswordChecker;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
public class SecurityControllerValidation {

    private final CompromisedPasswordChecker compromisedPasswordChecker;
    private final UserRepo userRepo;

    @Before("execution(* com.springflow.security.controller.SecurityController.registerUser(..))")
    public void validateBeforeRegisterUser(JoinPoint joinPoint) {

        Object[] args = joinPoint.getArgs();

        Map<String, List<String>> errors = new HashMap<>();

        if (args.length == 0 || !(args[0] instanceof LoginRequest request)) {
            throw new IllegalArgumentException("Invalid registration request");
        }

        // 1. Duplicate username validation
        if (userRepo.readUserByName(request.username()).isPresent()) {
            errors.put("username", List.of("Username is already registered"));
        }

        // 2. Compromised password validation
        var decision = compromisedPasswordChecker.check(request.password());
        if (decision.isCompromised()) {
            errors.put("password", List.of("Choose a strong password. This password has been compromised"));
        }

        if (!errors.isEmpty()) {
            throw new APIException("Registration validation failed", errors);
        }

        log.info("Registration validation successful for username: {}", request.username());
    }
}
