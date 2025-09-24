package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.Product;
import com.FreshCart.FreshCart.entity.Wishlist;
import com.FreshCart.FreshCart.response.ProductResponse;

import java.util.List;

public interface WishlistService {
    void addToWishlist( long productId);
    List<ProductResponse> getUserWishList();
    void deleteProductfromWishlist(long productId);
}
