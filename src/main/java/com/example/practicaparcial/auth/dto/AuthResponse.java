package com.example.practicaparcial.auth.dto;

public class AuthResponse {

    private String message;

    private String role;

    public AuthResponse() {
    }

    public AuthResponse(String message, String role) {
        this.message = message;
        this.role = role;
    }

    public String getMessage() {
        return message;
    }

    public String getRole() {
        return role;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setRole(String role) {
        this.role = role;
    }
}