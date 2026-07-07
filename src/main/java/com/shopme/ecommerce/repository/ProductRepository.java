package com.shopme.ecommerce.repository;

import com.shopme.ecommerce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Category id ke basis par products filter karne ke liye query automatic banegi
    List<Product> findByCategoryId(Long categoryId);
}
