package com.arpitha;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext= new ClassPathXmlApplicationContext("spring.xml");
        Dev obj = (Dev) applicationContext.getBean("dev");
    }
}
