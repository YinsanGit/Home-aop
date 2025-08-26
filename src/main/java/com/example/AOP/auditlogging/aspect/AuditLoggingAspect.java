package com.example.AOP.auditlogging.aspect;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.UUID;
@Aspect
@Component
public class AuditLoggingAspect {
    private static final Logger logger = LoggerFactory.getLogger(AuditLoggingAspect.class);

    @Pointcut("@annotation(com.example.AOP.auditlogging.annotation.AuditFilter)")
    public void auditMethods() {}

    @Around("auditMethods()")
    public Object logAuditInfo(ProceedingJoinPoint joinPoint) throws Throwable {
        UUID processUUID = UUID.randomUUID();
        long startTime = System.currentTimeMillis();


        logger.info("Request Start - UUID: {}, Timestamp: {}, Method: {}",
                processUUID, startTime, joinPoint.getSignature().toShortString());


        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;


        logger.info("Request End - UUID: {}, Duration: {}ms"
                , processUUID, duration);

        return result;
    }
}

