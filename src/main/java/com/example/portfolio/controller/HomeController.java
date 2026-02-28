package com.example.portfolio.controller;   // IMPORTANT: must match your main package

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Portfolio App is running 🚀";
    }
}