package com.transportmanagement.dto;

import com.transportmanagement.entity.TaskStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateTaskRequest(

        @NotBlank(message = "Title is mandatory")
        String title,

        String description,

        TaskStatus status,

        @NotNull(message = "Due date is mandatory")
        @Future(message = "Due date must be future date")
        LocalDate dueDate
) {
}
