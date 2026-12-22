package com.springproject.task_management_spring_boot.task;

import com.springproject.task_management_spring_boot.tag.TagResponse;

import java.time.Instant;
import java.util.Comparator;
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
        Instant updatedAt,
        List<TagResponse> tags
) {
    public static TaskResponse from(Task task) {
        List<TagResponse> tags = task.getTags().stream()
                .map(TagResponse::from)
                .sorted(Comparator.comparing(TagResponse::name))
                .toList();
        return new TaskResponse(
                task.getTaskId(), task.getTaskNo(), task.getTitle(), task.getDescription(), task.getNote(),
                task.getStatus(), task.getPriority(), task.getAssignee(), task.getCollaborator(),
                task.getCreator(), task.getLastEditor(), task.getDueDate(),
                task.getCreatedAt(), task.getUpdatedAt(), tags);
    }
}
