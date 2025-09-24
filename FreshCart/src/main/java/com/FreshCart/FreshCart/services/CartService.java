package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.CartItem;
import com.FreshCart.FreshCart.entity.Product;
import com.FreshCart.FreshCart.response.CartItemResponse;
import com.FreshCart.FreshCart.response.CartResponse;

import java.util.List;

public interface CartService  {
    void addProduct(Long productId, int quantity);
    CartResponse getUserCartItems();
    void deleteCartItems();
    void updateQuantity(int quantity, Long productId);
    void deleteOneItem(Long productId);
}
