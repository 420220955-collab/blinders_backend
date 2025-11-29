package com.blinders.blinders.service;

import com.blinders.blinders.dto.*;
import com.blinders.blinders.entity.User;
import com.blinders.blinders.repository.UserRepository;
import com.blinders.blinders.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    public ApiResponse<UserResponse> register(RegisterRequest request) {
        // Check if user already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            return ApiResponse.error("Email already registered");
        }
        
        // Create new user
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setAccessibilityConfig(request.getAccessibilityConfig());
        
        // Save user
        User savedUser = userRepository.save(user);
        
        // Create response
        UserResponse userResponse = new UserResponse();
        userResponse.setUserId(savedUser.getUserId());
        userResponse.setName(savedUser.getName());
        userResponse.setEmail(savedUser.getEmail());
        userResponse.setAccessibilityConfig(savedUser.getAccessibilityConfig());
        userResponse.setCreatedAt(savedUser.getCreatedAt());
        
        return ApiResponse.success("User registered successfully", userResponse);
    }
    
    public ApiResponse<LoginResponse> login(LoginRequest request) {
        // Find user by email
        User user = userRepository.findByEmail(request.getEmail())
                .orElse(null);
        
        if (user == null) {
            return ApiResponse.error("Invalid email or password");
        }
        
        // Verify password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return ApiResponse.error("Invalid email or password");
        }
        
        // Generate JWT token
        String token = jwtUtil.generateToken(user.getUserId(), user.getEmail());
        
        // Create user response
        UserResponse userResponse = new UserResponse();
        userResponse.setUserId(user.getUserId());
        userResponse.setName(user.getName());
        userResponse.setEmail(user.getEmail());
        userResponse.setAccessibilityConfig(user.getAccessibilityConfig());
        userResponse.setCreatedAt(user.getCreatedAt());
        
        // Create login response
        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken(token);
        loginResponse.setUser(userResponse);
        
        return ApiResponse.success("Login successful", loginResponse);
    }
}

