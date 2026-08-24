package com.root.taskmanager.controllers;

import com.root.taskmanager.dtos.CreateTaskRequest;
import com.root.taskmanager.dtos.TaskResponse;
import com.root.taskmanager.dtos.UpdateTaskRequest;
import com.root.taskmanager.entities.User;
import com.root.taskmanager.services.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @GetMapping
    public List<TaskResponse> getTasks(Authentication authentication){
        return taskService.getTasks((User) authentication.getPrincipal());
    }
    @GetMapping("/category/{category}")
    public List<TaskResponse> getTasks(
            @PathVariable String category,
            Authentication authentication
    ){
        return taskService.getTasks((User) authentication.getPrincipal(), category);
    }
    @PostMapping("/new")
    public ResponseEntity<String> createTask(
            @Valid @RequestBody CreateTaskRequest request,
            Authentication authentication
    ){
        if(taskService.createTask(
                request,
                (User) authentication.getPrincipal()))
            return ResponseEntity.ok("Task is added successfully");

        return ResponseEntity.badRequest().body("Category not found!");
    }
    @PutMapping("/{id}")
    public ResponseEntity<String> updateTask(
            @PathVariable int id,
            @Valid @RequestBody UpdateTaskRequest request,
            Authentication authentication
    ){

        if (taskService.updateTask(id, request, (User) authentication.getPrincipal()))
            return ResponseEntity.ok("Task is updated successfully");
        return ResponseEntity.badRequest().body("Refuse to Update: check your fields");
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(
            @PathVariable int id,
            Authentication authentication
    ) {
        if (taskService.deleteTask(
                id,
                (User) authentication.getPrincipal()
        )) {
            return ResponseEntity.ok("Task is deleted successfully");
        }

        return ResponseEntity.badRequest()
                .body("Task not found");
    }
}
