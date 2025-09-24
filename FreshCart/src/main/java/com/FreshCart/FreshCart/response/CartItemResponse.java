package com.FreshCart.FreshCart.response;

import java.math.BigDecimal;

public class CartItemResponse {
    private Long id ;
    private String productName ;
    private int quantity ;
    private BigDecimal price ;
    private BigDecimal totalPrice;

    public CartItemResponse(Long id, String productName, int quantity, BigDecimal price, BigDecimal totalPrice) {
        this.id = id;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
        this.totalPrice = totalPrice;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
