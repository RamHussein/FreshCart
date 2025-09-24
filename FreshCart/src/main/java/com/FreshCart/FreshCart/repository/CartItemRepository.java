package com.FreshCart.FreshCart.repository;

import com.FreshCart.FreshCart.entity.Cart;
import com.FreshCart.FreshCart.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
Optional<CartItem> findByCartIdAndProductId(Long cartId, Long productId);

}
