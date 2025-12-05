package com.example.feedbackapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/feedback/home")
    public String home() {
        return "home";
    }
}