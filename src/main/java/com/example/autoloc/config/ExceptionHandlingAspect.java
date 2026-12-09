package com.example.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExceptionHandlingAspect {

    @AfterThrowing(pointcut = "execution(* com.example.autoloc.services.*.*(..))", throwing = "exception")
    public void logAfterThrowing(JoinPoint joinPoint, Exception exception) {
        String methodName = joinPoint.getSignature().getName();

        log.error("AfterThrowing - Méthode concernée : " + methodName);
        log.error("AfterThrowing - Type de l'exception : " + exception.getClass().getSimpleName());
        log.error("AfterThrowing - Message d'erreur : " + exception.getMessage());
    }
}
