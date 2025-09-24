package com.FreshCart.FreshCart.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UpateUserInfo {
    @NotEmpty(message = "first name is required")
    @Size(min = 3, max = 20, message = "Your name must be atleast 3 char long")
    private String name ;

    @NotEmpty(message = "Email is required")
    @Email( message = "Invalid Email format")
    private String email ;

    @NotEmpty(message = "Phone is required")
    @Pattern(regexp = "^(01)[0-9]{9}$",
            message = "Invalid phone number format")
    private String phone ;

    public UpateUserInfo(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
