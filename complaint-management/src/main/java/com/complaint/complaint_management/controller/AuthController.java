package com.complaint.complaint_management.controller;


import org.springframework.web.bind.annotation.*;

import com.complaint.complaint_management.service.UserService;
import com.complaint.complaint_management.dto.RegisterRequest;
import com.complaint.complaint_management.dto.LoginRequest;
import com.complaint.complaint_management.dto.AuthResponse;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public AuthResponse register(
            @RequestBody RegisterRequest request) {

        return userService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request) {

        return userService.login(request);
    }
}

