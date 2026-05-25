package com.taskmanager.app.service.impl;

import com.taskmanager.app.dto.TaskResponseDTO;
import com.taskmanager.app.dto.TaskStatusDTO;
import com.taskmanager.app.entity.Task;
import com.taskmanager.app.entity.TaskPriority;
import com.taskmanager.app.entity.TaskStatus;
import com.taskmanager.app.exception.ResourceNotFoundException;
import com.taskmanager.app.mapper.TaskMapper;
import com.taskmanager.app.repository.TaskRepository;
import com.taskmanager.app.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {
    @Autowired
    TaskRepository taskRepository;

    @Override
    public List<TaskResponseDTO> getTasks() {
        return taskRepository.findAll().
                stream().map(TaskMapper::toDTO).toList();
    }

    @Override
    public Task createTask(Task task) {
        if (task.getTitle() == null) throw new IllegalArgumentException("Title is required.");

        TaskPriority pr = task.getPriority() != null ? task.getPriority() : TaskPriority.MEDIUM;
        TaskStatus st = task.getStatus() != null ? task.getStatus() : TaskStatus.TODO;

        Task createdTAsk = new Task(null,
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                pr,
                st,
                null,
                null);

        return taskRepository.save(createdTAsk);
    }

    @Override
    public Task getTaskById(UUID id) {
        return taskRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Task not found."));
    }

    @Override
    public Task deleteTask(UUID id) {
        Task task = taskRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Task not found."));
        taskRepository.deleteById(id);
        return task;
    }

    @Override
    public Task updateTask(UUID id, Task newTask) {
        Task updatedTask = taskRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Task not found."));
        updatedTask.setTitle(newTask.getTitle());
        updatedTask.setDescription(newTask.getDescription());
        updatedTask.setDueDate(newTask.getDueDate());
        updatedTask.setPriority(newTask.getPriority());
        updatedTask.setStatus(newTask.getStatus());
        return taskRepository.save(updatedTask);
    }

    @Override
    public Task updateTaskStatus(UUID id, TaskStatusDTO status) {
        Task updatedTask = taskRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Task not found."));
        updatedTask.setStatus(status.status());
        return taskRepository.save(updatedTask);
    }

    @Override
    public List<TaskResponseDTO> getTasksByPriority(TaskPriority priority) {
        return taskRepository.findByPriority(priority)
                .stream().map(TaskMapper::toDTO).toList();
    }

    @Override
    public List<TaskResponseDTO> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status)
                .stream().map(TaskMapper::toDTO).toList();
    }
}
