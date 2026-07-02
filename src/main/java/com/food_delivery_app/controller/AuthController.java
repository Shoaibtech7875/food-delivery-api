package com.food_delivery_app.controller;

import com.food_delivery_app.dto.AuthResponse;
import com.food_delivery_app.dto.LoginRequest;
import com.food_delivery_app.dto.RegisterRequest;
import com.food_delivery_app.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        String register = authService.register(request);
        return new ResponseEntity<>(register, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        AuthResponse login = authService.login(request);
        return new ResponseEntity<>(login,HttpStatus.ACCEPTED);

    }
}
