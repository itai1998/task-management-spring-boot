package com.springproject.task_management_spring_boot.task;

import java.time.Instant;
import java.util.List;

public record TaskResponse(
        String taskId,
        String taskNo,
        String title,
        String description,
        String note,
        Integer status,
        Integer priority,
        String assignee,
        List<String> collaborator,
        String creator,
        String lastEditor,
        Instant dueDate,
        Instant createdAt,
        Instant updatedAt
) {
    public static TaskResponse from(Task task) {
        return new TaskResponse(
                task.getTaskId(), task.getTaskNo(), task.getTitle(), task.getDescription(), task.getNote(),
                task.getStatus(), task.getPriority(), task.getAssignee(), task.getCollaborator(),
                task.getCreator(), task.getLastEditor(), task.getDueDate(),
                task.getCreatedAt(), task.getUpdatedAt());
    }
}
