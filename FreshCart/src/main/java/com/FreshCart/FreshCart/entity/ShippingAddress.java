package com.FreshCart.FreshCart.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Table(name = "shipping_address")
@Entity
public class ShippingAddress {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;


    @Column(nullable = false)
    @Size(min = 10, message = "Enter a detailed Address")
    private String shippingAddress;

    @Column(nullable = false)
    @Pattern(regexp = "^(01)[0-9]{9}$",
            message = "Invalid phone number format")
    private String phoneNumber;

    @Column(nullable = false)
    @Size(min = 3, max = 15, message = "Enter a valid city")
    private String city;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user ;


    public ShippingAddress(Long id, String shippingAddress, String phoneNumber, String city, User user) {
        this.id = id;
        this.shippingAddress = shippingAddress;
        this.phoneNumber = phoneNumber;
        this.city = city;
        this.user = user;
    }

    public ShippingAddress() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
