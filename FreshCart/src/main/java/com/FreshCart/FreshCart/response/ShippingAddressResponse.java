package com.FreshCart.FreshCart.response;

public class ShippingAddressResponse {
    private Long id ;
    private String shippingAddress ;
    private String phoneNumber ;
    private String city ;
    private String userName ;

    public ShippingAddressResponse(Long id, String shippingAddress, String phoneNumber, String city, String userName) {
        this.id = id;
        this.shippingAddress = shippingAddress;
        this.phoneNumber = phoneNumber;
        this.city = city;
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

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
