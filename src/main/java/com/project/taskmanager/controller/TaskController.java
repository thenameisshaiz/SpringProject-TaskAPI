package com.project.taskmanager.controller;

import com.project.taskmanager.entity.Task;
import com.project.taskmanager.payload.ApiResponse; // Import your new class
import com.project.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Slf4j // Keeps the logs we discussed
public class TaskController {

    private final TaskService taskService;

    // 1. Create Task
    @PostMapping
    public ResponseEntity<ApiResponse> createTask(@RequestBody @Valid Task task) {
        log.info("Request received to create task: {}", task.getTitle());
        Task savedTask = taskService.createTask(task);

        // Wrap the result in your Custom Response
        ApiResponse response = new ApiResponse(true, "Task created successfully!", savedTask);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // 2. Get All Tasks
    @GetMapping
    public ResponseEntity<ApiResponse> getAllTasks() {
        log.info("Request received to fetch all tasks");
        List<Task> tasks = taskService.getAllTasks();

        ApiResponse response = new ApiResponse(true, "All tasks fetched successfully", tasks);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // 3. Get Task By ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getTaskById(@PathVariable long id) {
        log.info("Request received to fetch task with id: {}", id);
        Task task = taskService.getTaskById(id);

        ApiResponse response = new ApiResponse(true, "Task found", task);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // 4. Delete Task
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteTask(@PathVariable long id) {
        log.info("Request received to delete task with id: {}", id);
        taskService.deleteTask(id);

        // Use the constructor that doesn't need data (just success & message)
        ApiResponse response = new ApiResponse(true, "Task deleted successfully");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}