package com.example.demoBaitap.bai5.services;

import org.springframework.stereotype.Service;

@Service
public class WelcomeService {

    public String getMessage(String username, String lang){
        if("vi".equals(lang)){
            return "Xin chào, " +username;
        }else {
            return "Hello, " +username;
        }
    }
}
