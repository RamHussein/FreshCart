package com.FreshCart.FreshCart.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterRequest {
    @NotEmpty(message = "first name is required")
    @Size(min = 3, max = 20, message = "Your name must be atleast 3 char long")
    private String name ;

    @NotEmpty(message = "Email is required")
    @Email( message = "Invalid Email format")
    private String email ;

    @NotEmpty(message = "Password is mandatory")
    @Size(min = 3, max =30, message= "Password must be at least 3 char long")
    private String password ;

    @NotEmpty(message = "Confirmed Password is mandatory")
    @Size(min = 3, max =30, message= " Confirmed Password must be at least 3 char long")
    private String confirmPassword ;


    @NotEmpty(message = "Phone number is mandatory")
    @Pattern(
            regexp = "^(01)[0-9]{9}$",
            message = "Phone number must be a valid Egyptian mobile (starts with 01, total 11 digits)"
    )
    private String phone;

    public RegisterRequest(String name, String email, String password, String phone, String confirmPassword) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.confirmPassword = confirmPassword;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}
