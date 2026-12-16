package com.springflow.unicore.exceptionHandler.customeException;

import com.springflow.customers.payload.dto.ErrorResponse;
import com.springflow.unicore.util.UnicoreMessages;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class ForbiddenAccessDeniedHandler implements AccessDeniedHandler {

    private final ObjectMapper objectMapper;

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException exception) throws IOException {

        ErrorResponse errorResponse = new ErrorResponse(request.getRequestURI(), HttpStatus.FORBIDDEN.value(), UnicoreMessages.ACCESS_DENIED.getMessage());

        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpStatus.FORBIDDEN.value());

        objectMapper.writeValue(response.getOutputStream(), errorResponse);
    }
}
