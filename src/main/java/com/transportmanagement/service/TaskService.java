package com.transportmanagement.service;

import com.transportmanagement.dto.CreateTaskRequest;
import com.transportmanagement.dto.UpdateTaskRequest;
import com.transportmanagement.entity.Task;
import com.transportmanagement.entity.TaskStatus;

import java.util.List;

public interface TaskService {

    Task createTask(CreateTaskRequest request);

    Task getTask(String id);

    Task updateTask(String id, UpdateTaskRequest request);

    void deleteTask(String id);

    List<Task> getAllTasks(TaskStatus status);
}
