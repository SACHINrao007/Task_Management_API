package com.transportmanagement.repository;

import com.transportmanagement.entity.Task;
import com.transportmanagement.entity.TaskStatus;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {

    Task save(Task task);

    Optional<Task> findById(String id);

    void delete(String id);

    List<Task> findAll();

    List<Task> findByStatus(TaskStatus status);

    boolean existsById(String id);
}
