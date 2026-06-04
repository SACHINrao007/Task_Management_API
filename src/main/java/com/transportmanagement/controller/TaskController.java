package com.transportmanagement.controller;

import com.transportmanagement.dto.CreateTaskRequest;
import com.transportmanagement.dto.UpdateTaskRequest;
import com.transportmanagement.entity.Task;
import com.transportmanagement.entity.TaskStatus;
import com.transportmanagement.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @PostMapping
    public ResponseEntity<Task> createTask(
            @Valid @RequestBody CreateTaskRequest request) {

        Task createdTask = service.createTask(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdTask);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(
            @PathVariable String id) {

        Task task = service.getTask(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(task);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable String id,
            @RequestBody UpdateTaskRequest request) {

        Task updatedTask =
                service.updateTask(id, request);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(updatedTask);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable String id) {

        service.deleteTask(id);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(
            @RequestParam(required = false)
            TaskStatus status) {

        List<Task> tasks =
                service.getAllTasks(status);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(tasks);
    }
}