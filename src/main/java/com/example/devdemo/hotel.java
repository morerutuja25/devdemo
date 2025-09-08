package com.example.devdemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hotel {
    @GetMapping("/hotels")
    public String getData() {
        return "Get Discount offer";
    }
}

