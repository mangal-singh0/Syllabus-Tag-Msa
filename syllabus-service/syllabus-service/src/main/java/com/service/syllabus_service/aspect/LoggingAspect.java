package com.service.syllabus_service.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    @Before("execution(* com.example.syllabus.service..*(..))")
    public void logBefore(JoinPoint jp) {
        System.out.println("➡️ " + jp.getSignature());
    }
    @AfterReturning(pointcut="execution(* com.example.syllabus.service..*(..))", returning="res")
    public void logAfter(JoinPoint jp, Object res) {
        System.out.println("✅ " + jp.getSignature() + " -> " + res);
    }
}

