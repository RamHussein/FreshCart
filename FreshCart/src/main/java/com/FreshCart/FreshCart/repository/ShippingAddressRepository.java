package com.FreshCart.FreshCart.repository;

import com.FreshCart.FreshCart.entity.ShippingAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShippingAddressRepository extends JpaRepository<ShippingAddress, Long> {
List<ShippingAddress> findByUserId(Long UserId);
Optional<ShippingAddress> findByUserIdAndId(Long userid, Long shippingaddressid);

}
