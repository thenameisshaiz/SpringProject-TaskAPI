package com.project.taskmanager.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userid", nullable = false, unique = true)
    private Long userId;

    @NotBlank(message = "Name is required") // Validation: Name cannot be empty
    @Column(nullable = false, length = 45)
    private String name;

    @NotBlank(message = "Email is required") // Validation: Email cannot be empty
    @Email(message = "Invalid email format") // Validation: Must contain @ symbol
    @Column(nullable = false, unique = true, length = 50)
    private String email;

    @NotBlank(message = "Mobile number is required") // Validation: Mobile cannot be empty
    @Size(min = 10, max = 15, message = "Mobile must be between 10 and 15 digits") // Validation: Length check
    @Column(nullable = false, unique = true, length = 15)
    private String mobile;

    @NotBlank(message = "Password is required") // Validation: Password cannot be empty
    @Size(min = 6, message = "Password must be at least 6 characters") // Validation: Minimum security
    @Column(nullable = false, length = 100) // Database: Space for hashed passwords
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) // Security: Never show password in API response
    private String password;

    @Column(name = "isActive", nullable = false)
    private boolean isActive = true; // Default to true so new users can login
}