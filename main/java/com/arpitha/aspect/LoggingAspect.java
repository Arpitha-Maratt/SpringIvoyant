package com.arpitha.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Pointcut("execution(* com.arpitha.service.*.*(..))")
    public void bankMethods() {}

    @Before("bankMethods()")
    public void beforeAdvice() {
        System.out.println("[Before] Method execution");
    }

    @After("bankMethods()")
    public void afterAdvice() {
        System.out.println("[After] Method executed");
    }

    @AfterReturning("bankMethods()")
    public void afterReturningAdvice() {
        System.out.println("[AfterReturning] Method executed successfully");
    }

    @AfterThrowing("bankMethods()")
    public void afterThrowingAdvice() {
        System.out.println("[AfterThrowing] Exception occurred");
    }

    @Around("bankMethods()")
    public Object aroundAdvice(ProceedingJoinPoint pjp) throws Throwable {
        System.out.println("[Around] Before method");
        Object result = null;
        try {
            result = pjp.proceed();
        } catch (Throwable t) {
            System.out.println("[Around] Exception: " + t.getMessage());
            throw t;
        }
        System.out.println("[Around] After method");
        return result;
    }
}
