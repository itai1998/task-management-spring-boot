package com.springproject.task_management_spring_boot.task;

import jakarta.validation.constraints.NotBlank;

import java.time.Instant;
import java.util.List;

public record TaskRequest(
        @NotBlank(message = "taskNo is required")
        String taskNo,

        @NotBlank(message = "title is required")
        String title,

        String description,
        String note,
        Integer status,
        Integer priority,
        String assignee,
        List<String> collaborator,
        Instant dueDate,

        @NotBlank(message = "editor is required")
        String editor
) {
}
