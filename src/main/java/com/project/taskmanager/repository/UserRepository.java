package com.project.taskmanager.repository;

import com.project.taskmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // 1. Core Lookups (For Login & Profile)
    Optional<User> findByEmail(String email);

    User findByMobile(String mobile);

    User findByName(String name);

    // 2. Registration Checks (Prevent duplicates)
    boolean existsByEmail(String email);

    boolean existsByMobile(String mobile);

    // Efficiently checks if EITHER exists in one shot
    boolean existsByEmailOrMobile(String email, String mobile);

    // 3. Login Checks (Direct Database verification)
    // Note: In real production, we usually check passwords in the Service layer (for hashing),
    // but we can keep these here to match your trainer's logic for now.
    boolean existsByEmailAndPassword(String email, String password);

    boolean existsByMobileAndPassword(String mobile, String password);
}