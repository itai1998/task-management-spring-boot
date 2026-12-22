package com.springproject.task_management_spring_boot.task;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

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
        String editor,

        @NotEmpty(message = "tagIds must contain at least one tag")
        List<@NotBlank(message = "tagIds must not contain blank values") String> tagIds
) {
}
