package com.project.taskmanager.service.impl;

import com.project.taskmanager.entity.User;
import com.project.taskmanager.exception.ResourceNotFoundException;
import com.project.taskmanager.payload.ApiResponse;
import com.project.taskmanager.repository.UserRepository;
import com.project.taskmanager.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    // =============================
    // 1. REGISTRATION LOGIC
    // =============================
    @Override
    public ApiResponse registerUser(User user) {
        // Check if user already exists (Email OR Mobile)
        if (userRepository.existsByEmailOrMobile(user.getEmail(), user.getMobile())) {
            log.warn("Registration failed: User already exists with email {} or mobile {}", user.getEmail(), user.getMobile());
            return new ApiResponse(false, "User already exists with this email or mobile", null);
        }

        // Save the new user
        User savedUser = userRepository.save(user);

        log.info("User registered successfully with id: {}", savedUser.getUserId());
        return new ApiResponse(true, "User registered successfully", savedUser);
    }

    // =============================
    // 2. LOGIN LOGIC
    // =============================
    @Override
    public ApiResponse loginUser(User loginDetails) {
        // Find the user by Email
        Optional<User> userOptional = userRepository.findByEmail(loginDetails.getEmail());

        if (userOptional.isEmpty()) {
            return new ApiResponse(false, "Invalid Email or Password", null);
        }

        User user = userOptional.get();

        // Check Password
        // Note: For now we compare strings. In production, use BCryptPasswordEncoder.matches()
        if (!user.getPassword().equals(loginDetails.getPassword())) {
            return new ApiResponse(false, "Invalid Email or Password", null);
        }

        // Check if Account is Active
        if (!user.isActive()) {
            return new ApiResponse(false, "Account is locked or inactive. Contact Admin.", null);
        }

        log.info("User logged in successfully: {}", user.getEmail());
        return new ApiResponse(true, "Login Successful", user);
    }

    // =============================
    // 3. GET ALL USERS
    // =============================
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // =============================
    // 4. GET USER BY ID
    // =============================
    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    // =============================
    // 5. DELETE USER
    // =============================
    @Override
    public void deleteUser(Long id) {
        // Check if user exists first; if not, throw exception
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        userRepository.delete(user);
        log.info("User with id {} deleted successfully", id);
    }
}