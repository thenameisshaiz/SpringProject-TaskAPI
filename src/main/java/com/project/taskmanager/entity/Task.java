package com.project.taskmanager.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data // 1. Lombok: Auto-generates getters, setters, toString
@Entity // 2. JPA: Tells Spring this is a Database Table
@Table(name = "tasks") // 3. JPA: Names the table "tasks" in the DB
public class Task {

    @Id // 4. Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 5. Auto Increment ID
    private long taskId;

    @Column(nullable = false) // 6. Column cannot be empty
    private String title;

    @Column(nullable = false)
    private String description;
}