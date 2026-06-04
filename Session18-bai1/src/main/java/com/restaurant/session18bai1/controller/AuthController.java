package com.restaurant.session18bai1.controller;

import com.restaurant.session18bai1.dto.request.*;
import com.restaurant.session18bai1.dto.response.AuthResponse;
import com.restaurant.session18bai1.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request){

        authService.register(request);

        return "Register success";
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request){

        return authService.login(request);
    }
}