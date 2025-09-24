package com.FreshCart.FreshCart.response;

public class UpdateUserInfoResponse {
    private String name;
    private String email;
    private String phone;

    public UpdateUserInfoResponse(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}
