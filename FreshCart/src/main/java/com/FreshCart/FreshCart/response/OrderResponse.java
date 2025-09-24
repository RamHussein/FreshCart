package com.FreshCart.FreshCart.response;

import com.FreshCart.FreshCart.entity.OrderItem;

import java.math.BigDecimal;
import java.util.List;

public class OrderResponse {
    private Long orderId ;
    private BigDecimal totalPrice ;
    private boolean delivered ;
    private boolean paid ;
    private String paymentMethod ;
    private ShippingAddressResponse shippingAddress ;
    private List<OrderItemResponse> orderItems ;

    public OrderResponse(Long orderId, BigDecimal totalPrice, boolean paid, boolean delivered, String paymentMethod, ShippingAddressResponse shippingAddress, List<OrderItemResponse> orderItems) {
        this.orderId = orderId;
        this.totalPrice = totalPrice;
        this.paid = paid;
        this.delivered = delivered;
        this.paymentMethod = paymentMethod;
        this.shippingAddress = shippingAddress;
        this.orderItems = orderItems;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public boolean isDelivered() {
        return delivered;
    }

    public void setDelivered(boolean delivered) {
        this.delivered = delivered;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public ShippingAddressResponse getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(ShippingAddressResponse shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public List<OrderItemResponse> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItemResponse> orderItems) {
        this.orderItems = orderItems;
    }
}
