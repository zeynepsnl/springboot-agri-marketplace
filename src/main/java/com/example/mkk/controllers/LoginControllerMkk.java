package com.example.mkk.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mkk.model.LoginRequestMkk;

@RestController//Spring MVC(Model, View and Controller), it combines @Controller and @ResponseBody
@RequestMapping("/login")//it will be mapped to this URL.

public class LoginControllerMkk {

	   @PostMapping
	    public ResponseEntity<String> login(@RequestBody LoginRequestMkk loginRequestMkk) {
	        return ResponseEntity.ok("Login request received");//HTTP 200 OK
	    }
    }

