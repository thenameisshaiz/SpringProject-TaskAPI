package com.project.taskmanager.controller;

import com.project.taskmanager.entity.User;
import com.project.taskmanager.payload.ApiResponse;
import com.project.taskmanager.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;

    // 1. REGISTER USER
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerUser(@RequestBody @Valid User user) {
        log.info("Request received to register user: {}", user.getEmail());

        ApiResponse response = userService.registerUser(user);

        // Log the response before sending it
        log.info("Response sent: {}", response);

        HttpStatus status = response.isSuccess() ? HttpStatus.CREATED : HttpStatus.BAD_REQUEST;
        return new ResponseEntity<>(response, status);
    }

    // 2. LOGIN USER
    @PostMapping("/login")
    public ResponseEntity<ApiResponse> loginUser(@RequestBody User user) {
        log.info("Request received to login user: {}", user.getEmail());

        ApiResponse response = userService.loginUser(user);

        log.info("Response sent: {}", response); // Log response

        HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.UNAUTHORIZED;
        return new ResponseEntity<>(response, status);
    }

    // 3. GET ALL USERS
    @GetMapping
    public ResponseEntity<ApiResponse> getAllUsers() {
        log.info("Request received to fetch all users");

        List<User> users = userService.getAllUsers();
        ApiResponse response = new ApiResponse(true, "Users fetched successfully", users);

        log.info("Response sent: Found {} users", users.size()); // Log count only to keep logs clean

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // 4. GET USER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getUserById(@PathVariable Long id) {
        log.info("Request received to fetch user with id: {}", id);

        User user = userService.getUserById(id);
        ApiResponse response = new ApiResponse(true, "User found", user);

        log.info("Response sent: {}", response); // Log response

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // 5. DELETE USER
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable Long id) {
        log.info("Request received to delete user with id: {}", id);

        userService.deleteUser(id);
        ApiResponse response = new ApiResponse(true, "User deleted successfully", null);

        log.info("Response sent: {}", response); // Log response

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}