package com.FreshCart.FreshCart.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ShippingAddressRequest {

    @NotEmpty(message = "You need to enter a shipping address")
    @Size(min = 10, message = "Enter a detailed Address")
    private String shippingAddress;

    @NotEmpty(message = "You need to enter a phone number")
    @Pattern(regexp = "^(01)[0-9]{9}$",
            message = "Invalid phone number format")
    private String phoneNumber;

    @NotEmpty(message = "You need to enter a city")
    @Size(min = 3, max = 15, message = "Enter a valid city")
    private String city;

    public ShippingAddressRequest(String shippingAddress, String phoneNumber, String city) {
        this.shippingAddress = shippingAddress;
        this.phoneNumber = phoneNumber;
        this.city = city;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
