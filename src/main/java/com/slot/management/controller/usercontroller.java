package com.slot.management.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("api/users")
public class usercontroller {
    @GetMapping("/health")
    public String getHealth(){
        return "Server is running";
    }
}
