package com.transportmanagement.service.impl;

import com.transportmanagement.dto.CreateTaskRequest;
import com.transportmanagement.dto.UpdateTaskRequest;
import com.transportmanagement.entity.Task;
import com.transportmanagement.entity.TaskStatus;
import com.transportmanagement.exception.TaskNotFoundException;
import com.transportmanagement.repository.TaskRepository;
import com.transportmanagement.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;

    @Override
    public Task createTask(CreateTaskRequest request) {

        Task task = Task.create(
                request.title(),
                request.description(),
                request.status(),
                request.dueDate()
        );

        return repository.save(task);
    }

    @Override
    public Task getTask(String id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id: " + id));
    }

    @Override
    public Task updateTask(String id, UpdateTaskRequest request) {

        Task existingTask = getTask(id);

        if (request.title() != null) {
            existingTask.setTitle(request.title());
        }

        if (request.description() != null) {
            existingTask.setDescription(request.description());
        }

        if (request.status() != null) {
            existingTask.setStatus(request.status());
        }

        if (request.dueDate() != null) {
            existingTask.setDueDate(request.dueDate());
        }

        return repository.save(existingTask);
    }

    @Override
    public void deleteTask(String id) {

        if (!repository.existsById(id)) {
            throw new TaskNotFoundException("Task not found with id: " + id);
        }

        repository.delete(id);
    }

    @Override
    public List<Task> getAllTasks(TaskStatus status) {

        if (status != null) {
            return repository.findByStatus(status);
        }

        return repository.findAll();
    }
}
