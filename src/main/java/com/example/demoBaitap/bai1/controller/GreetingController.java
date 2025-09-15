package com.example.demoBaitap.bai1.controller;

import com.example.demoBaitap.bai1.services.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/greet")
public class GreetingController {

    @Autowired
    private GreetingService greetingService;

    @GetMapping
    public String sayHello(String name){
        return greetingService.sayHello(name);
    }
}
