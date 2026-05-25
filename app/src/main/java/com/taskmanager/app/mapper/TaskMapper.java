package com.taskmanager.app.mapper;

import com.taskmanager.app.dto.TaskRequestDTO;
import com.taskmanager.app.dto.TaskResponseDTO;
import com.taskmanager.app.entity.Task;

public class TaskMapper {
    public static TaskResponseDTO toDTO(Task task){
        return new TaskResponseDTO(
                task.getId().toString(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getPriority(),
                task.getStatus()
        );
    }

    public static Task toEntity(TaskRequestDTO taskRequestDTO){
        Task task = new Task();
        task.setTitle(taskRequestDTO.title());
        task.setDescription(taskRequestDTO.description());
        task.setDueDate(taskRequestDTO.dueDate());
        task.setPriority(taskRequestDTO.priority());
        task.setStatus(taskRequestDTO.status());
        return task;
    }
}
