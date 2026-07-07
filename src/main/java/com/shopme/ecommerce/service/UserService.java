package com.shopme.ecommerce.service;

import com.shopme.ecommerce.dto.RegisterRequest;
import com.shopme.ecommerce.entity.User;

public interface UserService {
    // Naye user ko register karne ke liye method
    User registerUser(RegisterRequest request);
}
