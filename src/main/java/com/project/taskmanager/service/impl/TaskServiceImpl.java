package com.project.taskmanager.service.impl;

import com.project.taskmanager.entity.Task;
import com.project.taskmanager.exception.ResourceNotFoundException;
import com.project.taskmanager.repository.TaskRepository;
import com.project.taskmanager.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;

    @Override
    public Task createTask(Task task) {
        // Simple: Just save it.
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        // Simple: Get everything.
        return taskRepository.findAll();
    }

    @Override
    public Task getTaskById(Long taskId) {
        // Logic: Try to find it. If not found, throw OUR custom exception.
        return taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
    }

    @Override
    public void deleteTask(Long taskId) {
        // Logic: Check if it exists first using the method above
        Task task = getTaskById(taskId);

        // If we are here, it means the task exists (otherwise exception was thrown above)
        taskRepository.delete(task);
    }
}
