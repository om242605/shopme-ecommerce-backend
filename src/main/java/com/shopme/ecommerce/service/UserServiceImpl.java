package com.shopme.ecommerce.service;

import com.shopme.ecommerce.dto.RegisterRequest;
import com.shopme.ecommerce.entity.User;
import com.shopme.ecommerce.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // Injected password encoder

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User registerUser(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email is already registered!");
        }

        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        
        // YAHAN DEKHO: Plain password ko hash karke save kar rahe hain!
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        
        user.setRole(User.Role.CUSTOMER);

        return userRepository.save(user);
    }
}
