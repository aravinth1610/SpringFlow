package com.springflow.unicore.exceptionHandler;

import com.springflow.customers.payload.dto.ErrorResponse;
import com.springflow.unicore.exceptionHandler.customeException.APIException;
import io.micrometer.tracing.TraceContext;
import io.micrometer.tracing.Tracer;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final HttpServletRequest httpRequest;
    private final Tracer tracer;

    private ResponseEntity<ErrorResponse> buildErrorResponse(String schemaPath, HttpStatus status, String errorMessage, Map<String, ?> validationErrors) {
        TraceContext context = tracer.currentTraceContext().context();
        String traceId = "";
        if (context != null) {
            traceId = context.traceId();
        }
        ErrorResponse errorResponse = new ErrorResponse(schemaPath, status.value(), errorMessage, traceId, validationErrors);
        return new ResponseEntity<>(errorResponse, status);
    }

    private ResponseEntity<ErrorResponse> buildErrorResponse(String schemaPath, HttpStatus status, String errorMessage) {
        TraceContext context = tracer.currentTraceContext().context();
        String traceId = "";
        if (context != null) {
            traceId = context.traceId();
        }
        ErrorResponse errorResponse = new ErrorResponse(schemaPath, status.value(), errorMessage, traceId);
        return new ResponseEntity<>(errorResponse, status);
    }

    @ExceptionHandler(APIException.class)
    public ResponseEntity<ErrorResponse> APIException(APIException e, WebRequest webRequest) {
        System.out.println("API exception occurred:: "+ webRequest  );
      //  log.error("API exception occurred: {}", e.getMessage());
        return buildErrorResponse(httpRequest.getRequestURI(), HttpStatus.BAD_REQUEST, e.getMessage(), e.getErrors());
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> badCredentialsException(BadCredentialsException e, WebRequest webRequest) {
        System.out.println("API exception occurred:: "+ webRequest  );
        //  log.error("API exception occurred: {}", e.getMessage());
        return buildErrorResponse(httpRequest.getRequestURI(), HttpStatus.UNAUTHORIZED, e.getMessage());
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ErrorResponse> usernameNotFoundException(UsernameNotFoundException e, WebRequest webRequest) {
        System.out.println("API exception occurred:: "+ webRequest  );
        //  log.error("API exception occurred: {}", e.getMessage());
        return buildErrorResponse(httpRequest.getRequestURI(), HttpStatus.UNAUTHORIZED, e.getMessage());
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponse> authenticationException(AuthenticationException e, WebRequest webRequest) {
        System.out.println("API exception occurred:: "+ webRequest  );
        //  log.error("API exception occurred: {}", e.getMessage());
        return buildErrorResponse(httpRequest.getRequestURI(), HttpStatus.UNAUTHORIZED, e.getMessage());
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handlerException(Exception e, WebRequest webRequest) {
        System.out.println("webRequest:: "+ webRequest  );
        e.printStackTrace();
        return buildErrorResponse(httpRequest.getRequestURI(), HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ErrorResponse> handlerNullException(Exception e, WebRequest webRequest) {
        System.out.println("webRequest:: "+ webRequest  );
        return buildErrorResponse(httpRequest.getRequestURI(), HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> illegalArgumentException(IllegalArgumentException e, WebRequest webRequest) {
        System.out.println("webRequest:: "+ webRequest  );
        return buildErrorResponse(httpRequest.getRequestURI(), HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
    }

    // This is for request DTO Validation
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {

        Map<String, String> errors = new HashMap<>();
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        fieldErrors.forEach(error -> {
            System.out.println("DTO Request errors : "+ error);
            errors.put(error.getField(), error.getDefaultMessage());

        });
        return buildErrorResponse(httpRequest.getRequestURI(), HttpStatus.INTERNAL_SERVER_ERROR, "An error occurred while processing your request.", errors);
    }

    // This is for request Param Validation
    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ErrorResponse> handleMethodValidationException(HandlerMethodValidationException e) {
        Map<String, String> errors = new HashMap<>();

        e.getParameterValidationResults().forEach(result -> {
            System.out.println("Param Request errors : "+ result);
            String paramName = result.getMethodParameter().getParameterName();

            String messages = result.getResolvableErrors().stream().map(error -> error.getDefaultMessage())
                    .collect(Collectors.joining(","));
            errors.put(paramName, messages);
        });
        return buildErrorResponse(httpRequest.getRequestURI(), HttpStatus.INTERNAL_SERVER_ERROR, "An error occurred while processing your request.", errors);
    }
}
