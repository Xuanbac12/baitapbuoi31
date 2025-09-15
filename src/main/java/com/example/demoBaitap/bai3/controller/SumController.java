package com.example.demoBaitap.bai3.controller;

import com.example.demoBaitap.bai3.services.SumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sum")
public class SumController {

    @Autowired
    private SumService sumService;
    @GetMapping
    public int Sum(int a, int b){
        return sumService.Sum(a, b);

    }
}
