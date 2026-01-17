package com.project.taskmanager.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse {
    private boolean success;   // true or false
    private String message;    // "Task created!" or "Task not found"
    private Object data;       // The actual Task object (or null if error)

    // A helper constructor for when we just want to send a message (like Delete)
    public ApiResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
        this.data = null;
    }
}