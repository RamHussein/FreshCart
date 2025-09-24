package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.Cart;
import com.FreshCart.FreshCart.entity.CartItem;
import com.FreshCart.FreshCart.entity.Product;
import com.FreshCart.FreshCart.entity.User;
import com.FreshCart.FreshCart.repository.CartItemRepository;
import com.FreshCart.FreshCart.repository.CartRepository;
import com.FreshCart.FreshCart.repository.ProductRepository;
import com.FreshCart.FreshCart.repository.UserRepository;
import com.FreshCart.FreshCart.response.CartItemResponse;
import com.FreshCart.FreshCart.response.CartResponse;
import com.FreshCart.FreshCart.util.FindAutheticatedUser;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CartItemImp implements CartService {
    private final UserRepository userRepository ;
    private final ProductRepository productRepository ;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository ;
    private final FindAutheticatedUser findAutheticatedUser;

    public CartItemImp(UserRepository userRepository, ProductRepository productRepository, CartRepository cartRepository, CartItemRepository cartItemRepository, FindAutheticatedUser findAutheticatedUser) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.findAutheticatedUser = findAutheticatedUser;
    }

    @Override
    @Transactional
    public void addProduct(Long productId, int quantity) {
        User user = findAutheticatedUser.getAuthenticatedUser();
        Cart cart = cartRepository.findByUserId(user.getId()).orElseGet(()->{
            Cart newCart = new Cart();
            newCart.setUser(user);
            return cartRepository.save(newCart);

        });
        Product product = productRepository.findById(productId).orElseThrow(()-> new RuntimeException("No Product Found"));
if (product.getQuantity() <= 0){
    throw  new RuntimeException("Product is out of stock");

}

        CartItem cartItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), product.getId())
                .orElseGet(()->{
                   CartItem cartItem1 = new CartItem();
                   cartItem1.setCart(cart);
                   cartItem1.setProduct(product);
                   cartItem1.setQuantity(0);
                    cart.getItems().add(cartItem1);

                    return cartItem1 ;
                });

     int newQuantity =    cartItem.getQuantity() + quantity ;
     if(newQuantity > product.getQuantity()){
         throw new RuntimeException("Not enough stock! Available: " + product.getQuantity());
     }
     if(newQuantity >10){
         throw new RuntimeException("You can't add more than 10 items per product");

     }

     cartItem.setQuantity(newQuantity);
     BigDecimal totalPrice = cart.getItems().stream().map(cartitem -> cartitem.getProduct().getPrice().multiply(BigDecimal.valueOf(cartitem.getQuantity()))).reduce(BigDecimal.ZERO, BigDecimal::add);
     cart.setTotalPrice(totalPrice);
        cartItemRepository.save(cartItem);
        cartRepository.save(cart);
    }

    @Override
    @Transactional(readOnly = true)
    public CartResponse getUserCartItems() {

        User user = findAutheticatedUser.getAuthenticatedUser();
        Cart cart = cartRepository.findByUserId(user.getId()).orElseThrow(()-> new RuntimeException("Add products to have a cart"));
if (cart.getItems().isEmpty()){
    throw  new RuntimeException("Cart is Empty");
}
      return new CartResponse( cart.getItems().stream().map(cartItem -> new CartItemResponse(cartItem.getProduct().getId(), cartItem.getProduct().getTitle(), cartItem.getQuantity(), cartItem.getProduct().getPrice(), cartItem.getProduct().getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())) )).toList(), cart.getTotalPrice());

    }

    @Override
    @Transactional
    public void deleteCartItems() {
        User user = findAutheticatedUser.getAuthenticatedUser();
        Cart cart = cartRepository.findByUserId(user.getId()).orElseThrow(()-> new RuntimeException("Add products to have a cart"));

        cart.getItems().clear();
        cart.setTotalPrice(BigDecimal.ZERO);
        cartRepository.save(cart);
    }
@Transactional
    @Override
    public void updateQuantity(int quantity, Long productId) {

    User user = findAutheticatedUser.getAuthenticatedUser();
    Cart cart = cartRepository.findByUserId(user.getId()).orElseThrow(()-> new RuntimeException("Add products to have a cart"));
    Product product = productRepository.findById(productId).orElseThrow(()-> new RuntimeException("No Product Found"));
    CartItem cartItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), product.getId()).orElseThrow(() -> new RuntimeException("This product is not in your cart"));
    if(quantity > product.getQuantity()){
        throw new RuntimeException("Not enough stock! Available: " + product.getQuantity());
    }
    if(quantity >10){
        throw new RuntimeException("You can't add more than 10 items per product");

    }
    cartItem.setQuantity(quantity);
    cartItemRepository.save(cartItem);
    BigDecimal totalPrice = cart.getItems().stream()
            .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    cart.setTotalPrice(totalPrice);
    cartRepository.save(cart);

}

    @Override
    @Transactional
    public void deleteOneItem(Long productId) {
        User user = findAutheticatedUser.getAuthenticatedUser();
        Cart cart = cartRepository.findByUserId(user.getId()).orElseThrow(()-> new RuntimeException("Add products to have a cart"));
        Product product = productRepository.findById(productId).orElseThrow(()-> new RuntimeException("No Product Found"));
        CartItem cartItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), product.getId()).orElseThrow(() -> new RuntimeException("This product is not in your cart"));
cartItemRepository.delete(cartItem);
        cart.getItems().remove(cartItem);
        BigDecimal totalPrice = cart.getItems().stream()
                .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        cart.setTotalPrice(totalPrice);
        cartRepository.save(cart);

    }
}
