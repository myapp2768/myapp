package com.example.myapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.time.LocalDateTime;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("serverTime", LocalDateTime.now());
        model.addAttribute("javaVersion", "17.0.16");
        return "home";
    }

    @GetMapping("/api/hello")
    public String hello() {
        return "{\"message\": \"Hello World!\", \"status\": \"success\", \"timestamp\": \"" + LocalDateTime.now() + "\"}";
    }

    @GetMapping("/api/time")
    public String time() {
        return "{\"serverTime\": \"" + LocalDateTime.now() + "\", \"timezone\": \"UTC+8\"}";
    }

    @GetMapping("/api/health")
    public String health() {
        return "{\"status\": \"UP\", \"service\": \"myapp\", \"version\": \"1.0.0\"}";
    }
}