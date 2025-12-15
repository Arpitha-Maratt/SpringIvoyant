package com.arpitha.entity;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Scope("prototype")
public class Employee {
    @Autowired
        User user;

    public Employee(){
        System.out.println("Employee Initiated");
    }

    @PostConstruct
    public void init(){
        System.out.println("Employee hashCode:"+ this.hashCode() + "User HashCode:"+user.hashCode());
    }

}
