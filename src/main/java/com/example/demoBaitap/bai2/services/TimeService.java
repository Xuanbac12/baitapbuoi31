package com.example.demoBaitap.bai2.services;

import java.time.LocalDateTime;
import java.util.Date;

public class TimeService {

    public String getCurrentTime(){
        return "Thời gian hiện tại: " + LocalDateTime.now();
    }
}
