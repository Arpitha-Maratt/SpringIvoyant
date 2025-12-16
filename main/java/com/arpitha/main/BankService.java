package com.arpitha.main;


import org.springframework.stereotype.Service;

@Service
public class BankService {

    public BankService(){
        System.out.println("Money deposited");
    }

    public void withdraw(){
        System.out.println("Money withdraw");
    }

    public void transfer(){
        throw new RuntimeException("Transfer failed");
    }
    public void deposit() {
        System.out.println("Money deposited");
}}
