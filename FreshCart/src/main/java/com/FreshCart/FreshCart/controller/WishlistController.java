package com.FreshCart.FreshCart.controller;

import com.FreshCart.FreshCart.entity.Wishlist;
import com.FreshCart.FreshCart.response.ProductResponse;
import com.FreshCart.FreshCart.services.WishlistService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {
    private final WishlistService wishlistService;

    public WishlistController(WishlistService wishlistService) {
        this.wishlistService = wishlistService;
    }

    @PostMapping("/addtowishlist/{id}")
private void addToWishlist(@Valid @PathVariable long id){
        wishlistService.addToWishlist(id);

    }

    @GetMapping("/getWishlist")
    private List<ProductResponse> getUserWishlist(){
       return wishlistService.getUserWishList();

    }
    @DeleteMapping("/delete/{id}")
    private void deleteProductfromwishlist(@PathVariable long id){
        wishlistService.deleteProductfromWishlist(id);
    }

}
