package com.example.security.Seucrity.dto;

public class LoginResponse {

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    private String token;
}
