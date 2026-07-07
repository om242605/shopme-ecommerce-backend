package com.shopme.ecommerce.service;

import com.shopme.ecommerce.dto.CartItemRequest;
import com.shopme.ecommerce.entity.Cart;

public interface CartService {
    Cart addItemToCart(Long userId, CartItemRequest request);
    Cart getCartByUserId(Long userId);
    void clearCart(Long userId);
}
