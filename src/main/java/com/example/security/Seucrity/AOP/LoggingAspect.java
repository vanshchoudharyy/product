package com.example.security.Seucrity.AOP;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    @Before("execution(* com.example.security.Seucrity.*.*(..))")
    public void logBefore(){
        System.out.println("Method execution started");
    }
    @After("execution(* com.example.security.Seucrity.*.*(..))")
    public void logAfter(){
        System.out.println("method exection finished");
    }
}
