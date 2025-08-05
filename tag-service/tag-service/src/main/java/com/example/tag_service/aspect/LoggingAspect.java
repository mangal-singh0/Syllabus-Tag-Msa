package com.example.tag_service.aspect;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.service.tag_service.service.*.*(..))")
    public void logBefore(JoinPoint jp) {
        System.out.println("➡️ Method called: " + jp.getSignature());
    }

    @AfterReturning(pointcut = "execution(* com.service.tag_service.service.*.*(..))", returning = "res")
    public void logAfter(JoinPoint jp, Object res) {
        System.out.println("✅ Returned from: " + jp.getSignature() + " => " + res);
    }
}
