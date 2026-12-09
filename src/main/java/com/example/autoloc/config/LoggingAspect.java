package com.example.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {


    @Before("execution(* com.example.autoloc.services.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {

        String methodName = joinPoint.getSignature().getName();

        Object[] parameters = joinPoint.getArgs();

        log.info("Before - Méthode appelée : " + methodName);
        log.info("Before - Paramètres : " + Arrays.toString(parameters));
    }

    
    @After("execution(* com.example.autoloc.services.*.*(..))")
    public void logAfter(JoinPoint joinPoint) {

        String methodName = joinPoint.getSignature().getName();

        log.info("After - Méthode terminée : " + methodName);
    }
}
