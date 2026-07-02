package com.food_delivery_app.service;

import com.food_delivery_app.dto.AuthResponse;
import com.food_delivery_app.dto.LoginRequest;
import com.food_delivery_app.dto.RegisterRequest;

public interface AuthService {

    String register(RegisterRequest request);

    AuthResponse login(LoginRequest request);


}
