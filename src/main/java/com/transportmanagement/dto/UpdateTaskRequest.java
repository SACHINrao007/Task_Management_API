package com.transportmanagement.dto;


import com.transportmanagement.entity.TaskStatus;

import java.time.LocalDate;

public record UpdateTaskRequest(
        String title,
        String description,
        TaskStatus status,
        LocalDate dueDate
) {
}
