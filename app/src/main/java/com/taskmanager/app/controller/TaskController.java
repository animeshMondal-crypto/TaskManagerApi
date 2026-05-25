package com.taskmanager.app.controller;

import com.taskmanager.app.dto.TaskRequestDTO;
import com.taskmanager.app.dto.TaskResponseDTO;
import com.taskmanager.app.dto.TaskStatusDTO;
import com.taskmanager.app.entity.Task;
import com.taskmanager.app.entity.TaskPriority;
import com.taskmanager.app.entity.TaskStatus;
import com.taskmanager.app.mapper.TaskMapper;
import com.taskmanager.app.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    @Autowired
    TaskService taskService;

    @GetMapping
    ResponseEntity<List<TaskResponseDTO>> getAllTasks(@RequestParam(required = false) String priority, @RequestParam(required = false) String status){
        if(priority!=null && !priority.isBlank()){
            TaskPriority taskPriority = TaskPriority.valueOf(priority.toUpperCase());
            return ResponseEntity.ok(taskService.getTasksByPriority(taskPriority));
        }
        if(status!=null && !status.isBlank()){
            TaskStatus taskStatus = TaskStatus.valueOf(status.toUpperCase());
            return ResponseEntity.ok(taskService.getTasksByStatus(taskStatus));
        }
        List<TaskResponseDTO> response = taskService.getTasks();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    ResponseEntity<Task> getTaskById(@PathVariable UUID id){
        Task task =  taskService.getTaskById(id);
        return ResponseEntity.ok(task);
    }

    @PostMapping
    ResponseEntity<TaskResponseDTO> createTask(@Valid @RequestBody TaskRequestDTO taskRequestDTO){
        Task newTask = taskService.createTask(TaskMapper.toEntity(taskRequestDTO));
        return ResponseEntity.ok(TaskMapper.toDTO(newTask));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteTask(@PathVariable UUID id){
        Task deletedTask = taskService.deleteTask(id);
        System.out.println(deletedTask);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    ResponseEntity<TaskResponseDTO> updateTask(@PathVariable UUID id, @RequestBody TaskRequestDTO taskRequestDTO){
        Task updatedTask = taskService.updateTask(id, TaskMapper.toEntity(taskRequestDTO));
        return ResponseEntity.ok(TaskMapper.toDTO(updatedTask));
    }

    @PatchMapping("/{id}/status")
    ResponseEntity<TaskResponseDTO> updateTaskStatus(@PathVariable UUID id, @RequestBody TaskStatusDTO status){
        Task updatedStatusTask = taskService.updateTaskStatus(id, status);
        return ResponseEntity.ok(TaskMapper.toDTO(updatedStatusTask));
    }

}
