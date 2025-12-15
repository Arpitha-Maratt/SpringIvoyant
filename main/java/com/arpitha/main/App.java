package com.arpitha.main;

import com.arpitha.service.BankService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        BankService bankService = context.getBean("bankService", BankService.class);
        bankService.withdrawMoney();
    }
}
