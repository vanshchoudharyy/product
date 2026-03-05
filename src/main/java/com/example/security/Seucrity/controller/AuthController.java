package com.example.security.Seucrity.controller;

import com.example.security.Seucrity.config.JwtUtil;
import com.example.security.Seucrity.dto.LoginRequest;
import com.example.security.Seucrity.dto.LoginResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private JwtUtil jwtUtil;
    @PostMapping("/Login")
    public LoginResponse login(@RequestBody LoginRequest request){
        String token = jwtUtil.generateToken(request.getUsername());

        LoginResponse response = new LoginResponse();
        response.setToken(token);
        return response;
    }
}
