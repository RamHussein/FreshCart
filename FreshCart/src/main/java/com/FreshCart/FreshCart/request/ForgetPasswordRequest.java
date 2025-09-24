package com.FreshCart.FreshCart.request;

import jakarta.validation.constraints.Email;

public class ForgetPasswordRequest {
    @Email(message = "Invalid Email format")
    private String email;

    public ForgetPasswordRequest(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
