package com.taskmanager.app.service;

import com.taskmanager.app.dto.TaskRequestDTO;
import com.taskmanager.app.dto.TaskResponseDTO;
import com.taskmanager.app.dto.TaskStatusDTO;
import com.taskmanager.app.entity.Task;
import com.taskmanager.app.entity.TaskPriority;
import com.taskmanager.app.entity.TaskStatus;

import java.util.List;
import java.util.UUID;

public interface TaskService {
    List<TaskResponseDTO> getTasks();
    Task createTask(Task task);
    Task getTaskById(UUID id);
    Task deleteTask(UUID id);
    Task updateTask(UUID id, Task task);
    Task updateTaskStatus(UUID id, TaskStatusDTO status);
    List<TaskResponseDTO> getTasksByPriority(TaskPriority priority);
    List<TaskResponseDTO> getTasksByStatus(TaskStatus status);
}
