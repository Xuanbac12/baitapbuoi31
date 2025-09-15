package com.example.demoBaitap.bai4.controller;

import com.example.demoBaitap.bai4.services.CalculatorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calc")
public class CalculatorController {

   public final CalculatorService calculatorService;

   public CalculatorController(CalculatorService calculatorService){
       this.calculatorService = calculatorService;
   }

    @GetMapping("/add")
    public String add(int a, int b) {
        return "Kết quả: " + calculatorService.add(a, b);
    }

    @GetMapping("/subtract")
    public String subtract(int a,  int b) {
        return "Kết quả: " + calculatorService.subtract(a, b);
    }

    @GetMapping("/multiply")
    public String multiply( int a, int b) {
        return "Kết quả: " + calculatorService.multiply(a, b);
    }

    @GetMapping("/divide")
    public String divide( int a,  int b) {
        try {
            return "Kết quả: " + calculatorService.divide(a, b);
        } catch (ArithmeticException e) {
            return "Lỗi: " + e.getMessage();
        }
    }

}
