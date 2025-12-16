package com.arpitha.service;


import com.arpitha.main.BankService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan(basePackages = "com.arpitha")
@EnableAspectJAutoProxy
public class AppConfig {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        BankService bankService = context.getBean(BankService.class);

        bankService.transfer();
        bankService.withdraw();

        try {
            bankService.transfer();
        } catch (Exception e) {
            // ignored for demo
        }

        context.close();
    }

}
