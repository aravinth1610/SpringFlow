package com.springflow.unicore.aspect;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class LoggingAspect {

    private final ObjectMapper objectMapper;

    // Date format: 23/11/2026 22:30:15.206
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS").withZone(ZoneId.of("Asia/Kolkata"));

    @Pointcut("""
            execution(* com..controller..*(..)) ||
            execution(* com..services..*(..))
            """)
    public void appPointcut() {}

    @Around("appPointcut()")
    public Object auditManager(ProceedingJoinPoint joinPoint) throws Throwable {

        String methodName = joinPoint.getSignature().getName();
        String methodSignature = joinPoint.getSignature().toShortString();
        String className = joinPoint.getTarget().getClass().getSimpleName();

        Object[] arguments = joinPoint.getArgs();

        // Request start time
        long startDateTime = System.currentTimeMillis();
        long startTime = System.nanoTime();

        String formattedStartTime = DATE_FORMATTER.format(Instant.ofEpochMilli(startDateTime));

        log.info("REQUEST | StartTime: [{}] | Class: [{}] | Method: [{}] | Signature: [{}] | Arguments: [{}]", formattedStartTime, className, methodName, methodSignature, toJson(arguments));

        try {

            Object result = joinPoint.proceed();

            log.info("RESPONSE | Class: [{}] | Method: [{}] | Result: [{}]", className, methodName, toJson(result));

            return result;

        } catch (Throwable exception) {

            log.error("EXCEPTION | Class: [{}] | Method: [{}] | Exception: [{}] | Message: [{}]", className, methodName, exception.getClass().getSimpleName(), exception.getMessage(), exception);

            throw exception;

        } finally {

            // Request end time
            long endDateTime = System.currentTimeMillis();

            String formattedEndTime = DATE_FORMATTER.format(Instant.ofEpochMilli(endDateTime));

            // Execution time in milliseconds
            long executionTime = (System.nanoTime() - startTime) / 1_000_000;

            log.info("EXECUTION | StartTime: [{}] | EndTime: [{}] | ExecutionTime: [{}] ms | Class: [{}] | Method: [{}]", formattedStartTime, formattedEndTime, executionTime, className, methodName);
        }
    }

    private String toJson(Object object) {

        try {
            return objectMapper.writeValueAsString(object);
        } catch (Exception exception) {
            log.warn("Unable to serialize logging object: {}", exception.getMessage());
            return String.valueOf(object);
        }
    }
}
