package com.arpitha;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class Dev {

    private Laptop laptop;

    public Dev() {
        System.out.println("dev default constructor");
    }
    public Dev(Laptop laptop)
        {
            this.laptop = laptop;
           System.out.println("Dev constructor");
        }

        @PostConstruct
        public void init() {
            System.out.println("User object hashcode" + this.hashCode());
        }

}
