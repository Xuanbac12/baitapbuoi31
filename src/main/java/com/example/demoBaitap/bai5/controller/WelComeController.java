package com.example.demoBaitap.bai5.controller;

import com.example.demoBaitap.bai5.services.WelcomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/welcome")
public class WelComeController {

    @Autowired
    private WelcomeService welcomeService;

    @GetMapping("/{username}")
    public String getMessage(@PathVariable String username, @RequestParam (defaultValue = "en")     String lang){
        return welcomeService.getMessage(username, lang);
    }
}
