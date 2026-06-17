package com.example.ecommerce.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    // access is restricted to ROLE_ADMIN in SecurityConfig
    @GetMapping("/admin")
    public String adminDashboard() {
        return "admin";
    }
}