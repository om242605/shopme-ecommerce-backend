package com.shopme.ecommerce.repository;

import com.shopme.ecommerce.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // Kisi user ke saare purane orders dekhne ke liye query
    List<Order> findByUserId(Long userId);
}
