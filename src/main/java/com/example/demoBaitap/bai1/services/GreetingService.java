package com.example.demoBaitap.bai1.services;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public String sayHello(String name){
        return "Hello, " +name + "!";
    }
}
