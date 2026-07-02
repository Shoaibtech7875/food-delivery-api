package com.food_delivery_app.implementation;

import com.food_delivery_app.dto.AuthResponse;
import com.food_delivery_app.dto.LoginRequest;
import com.food_delivery_app.dto.RegisterRequest;
import com.food_delivery_app.entity.Role;
import com.food_delivery_app.entity.User;
import com.food_delivery_app.repository.UserRepository;
import com.food_delivery_app.security.JwtFilter;
import com.food_delivery_app.security.JwtService;
import com.food_delivery_app.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImple implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public String register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email already exists");
        }
        User user=new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhoneNumber(request.getPhoneNumber());
        user.setRole(Role.CUSTOMER);

        userRepository.save(user);
        return "User registered successfully";
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                     new UsernamePasswordAuthenticationToken(
                    request.getEmail(),
                request.getPassword()));

        String token=jwtService.generateToken(request.getEmail());
        return new AuthResponse(token);
    }
}
