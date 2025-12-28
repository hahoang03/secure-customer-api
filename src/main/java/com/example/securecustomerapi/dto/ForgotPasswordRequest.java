package com.example.securecustomerapi.dto;

public class ForgotPasswordRequest {

    private String email;

    // Constructor mặc định
    public ForgotPasswordRequest() {
    }

    public ForgotPasswordRequest(String email) {
        this.email = email;
    }

    // Getter & Setter
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
