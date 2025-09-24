package com.FreshCart.FreshCart.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Table(name = "orders")
@Entity
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;
@Column(name = "total_price", nullable = false)
    private BigDecimal totalprice ;

    @Column(name = "isDelivered", nullable = false)
    private boolean isDelivered = false ;


    @Column(name = "isPaid", nullable = false)
    private boolean isPaid = false ;


    @Column(name = "paymentmethod", nullable = false)
    private String paymentMethod  ;




    @ManyToOne
    private User user;


    @ManyToOne
    private ShippingAddress shippingAddress;
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items = new ArrayList<>();

    public Order() {
    }

    public Order(Long id, BigDecimal totalprice, boolean isPaid, boolean isDelivered, String paymentMethod, User user, ShippingAddress shippingAddress, List<OrderItem> items) {
        this.id = id;
        this.totalprice = totalprice;
        this.isPaid = isPaid;
        this.isDelivered = isDelivered;
        this.paymentMethod = paymentMethod;
        this.user = user;
        this.shippingAddress = shippingAddress;
        this.items = items;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getTotalprice() {
        return totalprice;
    }

    public void setTotalprice(BigDecimal totalprice) {
        this.totalprice = totalprice;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public boolean isDelivered() {
        return isDelivered;
    }

    public void setDelivered(boolean delivered) {
        isDelivered = delivered;
    }


    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public ShippingAddress getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(ShippingAddress shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }
}
