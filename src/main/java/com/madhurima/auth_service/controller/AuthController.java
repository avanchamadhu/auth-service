package com.madhurima.auth_service.controller;

import com.madhurima.auth_service.dto.LoginRequest;
import com.madhurima.auth_service.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return service.login(request.getUsername(), request.getPassword());
    }
}