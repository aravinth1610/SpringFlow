package com.springflow.unicore.aspect;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class ExceptionAuditAspect {

    private final ObjectMapper objectMapper;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneId.of("Asia/Kolkata"));

    @AfterThrowing(pointcut = "execution(* com..controller..*(..))", throwing = "exception")
    public void logAfterException(JoinPoint joinPoint, Throwable exception) {

        long timestamp = System.currentTimeMillis();
        String formattedDateTime = DATE_FORMATTER.format(Instant.ofEpochMilli(timestamp));

        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        String methodSignature = joinPoint.getSignature().toShortString();
        Object[] arguments = joinPoint.getArgs();

        log.error("EXCEPTION | Time: [{}] | Class: [{}] | Method: [{}] | Signature: [{}] | Arguments: [{}] | ExceptionType: [{}] | Message: [{}]", formattedDateTime, className, methodName, methodSignature, toJson(arguments), exception.getClass().getSimpleName(), exception.getMessage(), exception);
    }

    private String toJson(Object object) {

        try {
            return objectMapper.writeValueAsString(object);
        } catch (Exception exception) {
            log.warn("Unable to serialize exception audit data: {}", exception.getMessage());
            return "[Unable to serialize arguments]";
        }
    }
}
