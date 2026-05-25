package com.taskmanager.app.dto;

import com.taskmanager.app.entity.TaskPriority;
import com.taskmanager.app.entity.TaskStatus;

import java.time.LocalDate;

public record TaskResponseDTO(String id,String title,
                              String description,
                              LocalDate dueDate,
                              TaskPriority priority,
                              TaskStatus status) {
}
