package com.transportmanagement.repository;


import com.transportmanagement.entity.Task;
import com.transportmanagement.entity.TaskStatus;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryTaskRepository implements TaskRepository {

    private final Map<String, Task> taskStore = new ConcurrentHashMap<>();

    @Override
    public Task save(Task task) {
        taskStore.put(task.getId(), task);
        return task;
    }

    @Override
    public Optional<Task> findById(String id) {
        return Optional.ofNullable(taskStore.get(id));
    }

    @Override
    public void delete(String id) {
        taskStore.remove(id);
    }

    @Override
    public List<Task> findAll() {
        return taskStore.values()
                .stream()
                .sorted(Comparator.comparing(Task::getDueDate))
                .toList();
    }

    @Override
    public List<Task> findByStatus(TaskStatus status) {
        return taskStore.values()
                .stream()
                .filter(task -> task.getStatus() == status)
                .sorted(Comparator.comparing(Task::getDueDate))
                .toList();
    }

    @Override
    public boolean existsById(String id) {
        return taskStore.containsKey(id);
    }
}
