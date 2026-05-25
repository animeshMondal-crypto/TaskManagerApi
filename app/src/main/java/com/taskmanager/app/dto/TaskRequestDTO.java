package com.taskmanager.app.dto;

import com.taskmanager.app.entity.TaskPriority;
import com.taskmanager.app.entity.TaskStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TaskRequestDTO(
        @NotBlank(message = "Title is required")
                      String title,
                      @NotBlank(message = "Description is required")
                      @Size(min=10, max=100, message = "Description must be between 10 to 100 characters")
                      String description,
                      @Future(message = "Due date must be in the future")
                      LocalDate dueDate,
                      TaskPriority priority,
                      TaskStatus status) {

}
