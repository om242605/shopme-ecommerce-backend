package com.shopme.ecommerce.service;

import com.shopme.ecommerce.dto.ProductRequest;
import com.shopme.ecommerce.entity.Product;
import java.util.List;

public interface ProductService {
    Product addProduct(ProductRequest request);
    List<Product> getAllProducts();
    List<Product> getProductsByCategory(Long categoryId);
    Product getProductById(Long id);
}
