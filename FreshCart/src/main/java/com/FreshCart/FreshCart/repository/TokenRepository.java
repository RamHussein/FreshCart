package com.FreshCart.FreshCart.repository;

import com.FreshCart.FreshCart.entity.PasswordResetToken;
import com.FreshCart.FreshCart.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface TokenRepository extends JpaRepository<PasswordResetToken, Long> {
    Optional<PasswordResetToken> findByToken(String token);
    void deleteByUser(User user);
}
