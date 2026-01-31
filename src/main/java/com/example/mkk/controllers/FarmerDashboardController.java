package com.example.mkk.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/FarmerDashboard")
public class FarmerDashboardController {

    @GetMapping
    public String getFarmerDashboard() {
        return "Welcome, Farmer! This is your dashboard.";
    }
}
