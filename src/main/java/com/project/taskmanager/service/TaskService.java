package com.project.taskmanager.service;

import com.project.taskmanager.entity.Task;

import java.util.List;

public interface TaskService {
    Task createTask(Task task);
    List<Task> getAllTasks();
    Task getTaskById(Long taskId);
    void deleteTask(Long taskId);
}
