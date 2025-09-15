package com.example.demoBaitap.bai2.config;

import com.example.demoBaitap.bai2.services.TimeService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Date;

@Configuration
public class AppConfig {

    @Bean
    public TimeService timeService(){
        TimeService timeService = new TimeService();
         return timeService;
    }
}
