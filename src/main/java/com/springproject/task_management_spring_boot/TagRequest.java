package com.springproject.task_management_spring_boot;

public record TagRequest(
        String name,
        String color,
        boolean isCommon
) {
}
