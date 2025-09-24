package com.FreshCart.FreshCart.controller;

import com.FreshCart.FreshCart.entity.CartItem;
import com.FreshCart.FreshCart.response.CartItemResponse;
import com.FreshCart.FreshCart.response.CartResponse;
import com.FreshCart.FreshCart.services.CartService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/addToCart")
    private String addToCart(@RequestParam Long id, @Valid @RequestParam(required = false, defaultValue = "1") int quantity){
        cartService.addProduct(id, quantity);
        return "Product Added Successfully";
    }
    @GetMapping("/getUserCart")
    private CartResponse  getUserCart(){
      return  cartService.getUserCartItems();
    }
    @DeleteMapping("/clearUserCart")
    private void  deleteUserCart(){
          cartService.deleteCartItems();
    }
    @PutMapping("/updateCartQuantity/{id}")
    private void  updateQuantity(@RequestParam int quantity,@PathVariable Long id){
        cartService.updateQuantity(quantity, id);
    }
    @DeleteMapping("/deleteProductFromCart/{id}")
    private void  deleteUserProductCart(@PathVariable Long id){
        cartService.deleteOneItem(id);
    }
}
