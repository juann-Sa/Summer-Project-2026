package com.example.transfer_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController{

    @GetMapping("/test")
    public String testApi(){
        return "The backend engine is alive, catching requests, and ready for Phase 2!";
    }
}


