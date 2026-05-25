package com.taskmanager.app.repository;

import com.taskmanager.app.entity.Task;
import com.taskmanager.app.entity.TaskPriority;
import com.taskmanager.app.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {
    List<Task> findByPriority(TaskPriority priority);
    List<Task> findByStatus(TaskStatus status);
}
