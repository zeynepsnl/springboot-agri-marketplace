package com.example.mkk.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/UserDashboard")
public class UserDashboardController {

    @GetMapping
    public String getUserDashboard() {
        return "Welcome, User! This is your dashboard.";
    }
}
