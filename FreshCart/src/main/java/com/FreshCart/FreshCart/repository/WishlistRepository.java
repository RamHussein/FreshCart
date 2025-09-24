package com.FreshCart.FreshCart.repository;

import com.FreshCart.FreshCart.entity.Product;
import com.FreshCart.FreshCart.entity.User;
import com.FreshCart.FreshCart.entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface WishlistRepository extends JpaRepository<Wishlist, Long> {

    Optional<Wishlist> findByUserAndProduct(User user, Product product);
    List<Wishlist> findByUser(User user);
}
