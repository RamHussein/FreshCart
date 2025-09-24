package com.FreshCart.FreshCart.entity;

import jakarta.persistence.*;

@Table(name = "wishlist")
@Entity
public class Wishlist {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long wishlist_id ;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user ;


    @ManyToOne(fetch = FetchType.LAZY)
    private Product product;

    public Wishlist() {
    }

    public Wishlist(User user, long wishlist_id, Product product) {
        this.user = user;
        this.wishlist_id = wishlist_id;
        this.product = product;
    }

    public long getWishlist_id() {
        return wishlist_id;
    }

    public void setWishlist_id(long wishlist_id) {
        this.wishlist_id = wishlist_id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}
