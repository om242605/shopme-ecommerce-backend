package com.shopme.ecommerce.service;

import com.shopme.ecommerce.dto.OrderRequest;
import com.shopme.ecommerce.entity.Order;
import java.util.List;

public interface OrderService {
    Order placeOrder(OrderRequest request);
    List<Order> getOrdersByUserId(Long userId);
    void cancelOrder(Long orderId); // New cancel blueprint link
}
