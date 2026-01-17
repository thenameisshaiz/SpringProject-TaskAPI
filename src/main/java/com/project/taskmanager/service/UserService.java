package com.project.taskmanager.service;

import com.project.taskmanager.entity.User;
import com.project.taskmanager.payload.ApiResponse;

import java.util.List;

public interface UserService {

    // 1. Register a new user
    ApiResponse registerUser(User user);

    // 2. Login a user
    ApiResponse loginUser(User user);

    // 3. Get All Users
    List<User> getAllUsers();

    // 4. Get Single User by ID
    User getUserById(Long id);

    // 5. Delete User
    void deleteUser(Long id);
}