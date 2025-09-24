package com.FreshCart.FreshCart.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class ResetPasswordRequest {
    @Email(message = "Invalid Email format")
    private String email;


    private String token ;

    @NotEmpty(message = "new Password is mandatory")
    @Size(min = 5, max= 30, message = "new Password must be atleast 5 words")
    private String newPassword ;

    @NotEmpty(message = "Confirmed Password is mandatory")
    @Size(min = 5, max= 30, message = "Confirmed Password must be atleast 5 words")
    private String confirmPassword ;

    public ResetPasswordRequest(String email, String token, String newPassword, String confirmPassword) {
        this.email = email;
        this.token = token;
        this.newPassword = newPassword;
        this.confirmPassword = confirmPassword;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}
