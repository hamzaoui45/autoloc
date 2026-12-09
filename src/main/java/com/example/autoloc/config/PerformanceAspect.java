package com.example.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {


    @Around("execution(* com.example.autoloc.services.*.*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long executionTime = System.currentTimeMillis() - start;
        log.info("Around - Méthode : " + methodName + " exécutée en " + executionTime + " ms");
        if (executionTime > 1000) {
            log.warn("Around - Méthode lente : " + methodName + " a dépassé 1000 ms (" + executionTime + " ms)");
        }
        return result;
    }
}
