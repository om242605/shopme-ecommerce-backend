package com.shopme.ecommerce.service;

import com.shopme.ecommerce.dto.OrderRequest;
import com.shopme.ecommerce.entity.*;
import com.shopme.ecommerce.repository.CartRepository;
import com.shopme.ecommerce.repository.OrderRepository;
import com.shopme.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    @Autowired
    private JavaMailSender mailSender; // Forced Autowire for testing configuration trace

    public OrderServiceImpl(OrderRepository orderRepository, CartRepository cartRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Order placeOrder(OrderRequest request) {
        Long userId = request.getUserId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Cart is empty!"));

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cannot place order, cart is empty!");
        }

        Order order = new Order();
        order.setUser(user);
        order.setStatus(Order.OrderStatus.PENDING);

        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getProduct().getPrice());

            BigDecimal itemTotal = cartItem.getProduct().getPrice().multiply(new BigDecimal(cartItem.getQuantity()));
            totalAmount = totalAmount.add(itemTotal);

            orderItems.add(orderItem);
        }

        order.setTotalAmount(totalAmount);
        order.setOrderItems(orderItems);

        Order savedOrder = orderRepository.save(order);

        cart.getItems().clear();
        cartRepository.save(cart);

        // DIRECT UNCONDITIONAL MAIL TRIGGER BLOCK
        try {
            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setTo(user.getEmail());
            mail.setSubject("⚡ ShopMe - Order Placed Successfully! #ORD-" + savedOrder.getId());
            mail.setText("Hello " + user.getFirstName() + ",\n\n" +
                         "Thank you for shopping at ShopMe! Your order has been placed successfully.\n\n" +
                         "Order Reference ID: #ORD-" + savedOrder.getId() + "\n" +
                         "Total Bill Amount: ₹" + savedOrder.getTotalAmount() + "\n\n" +
                         "We will dispatch your items shortly.");
            mailSender.send(mail);
            System.out.println("=======> MAIL ENGINE SUCCESS: Sent to " + user.getEmail());
        } catch (Exception e) {
            System.err.println("=======> MAIL ENGINE ERROR LOG: " + e.getMessage());
            e.printStackTrace();
        }

        return savedOrder;
    }

    @Override
    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    @Override
    public void cancelOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found."));
        order.setStatus(Order.OrderStatus.CANCELLED);
        orderRepository.save(order);
    }
}
