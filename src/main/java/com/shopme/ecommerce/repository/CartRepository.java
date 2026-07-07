package com.shopme.ecommerce.repository;

import com.shopme.ecommerce.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    // User ID ke basis par uska cart dhoondhne ke liye
    Optional<Cart> findByUserId(Long userId);
}
