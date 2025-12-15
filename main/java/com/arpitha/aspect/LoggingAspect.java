package com.arpitha.aspect;


public class LoggingAspect {
    public void beforeAdvice(){
        System.out.println("Before method :logging started");
    }
    public void afterAdvice(){
        System.out.println("After methid : Logging completd");
    }
}

