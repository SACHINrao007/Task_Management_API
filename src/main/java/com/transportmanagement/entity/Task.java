package com.transportmanagement.entity;


import lombok.*;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    private String id;

    private String title;

    private String description;

    private TaskStatus status;

    private LocalDate dueDate;

    public static Task create(
            String title,
            String description,
            TaskStatus status,
            LocalDate dueDate) {

        return Task.builder()
                .id(UUID.randomUUID().toString())
                .title(title)
                .description(description)
                .status(status == null ? TaskStatus.PENDING : status)
                .dueDate(dueDate)
                .build();
    }
}
