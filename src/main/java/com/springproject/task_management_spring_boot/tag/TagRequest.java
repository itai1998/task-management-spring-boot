package com.springproject.task_management_spring_boot.tag;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TagRequest(
        @NotBlank(message = "name is required")
        String name,

        @NotBlank(message = "color is required")
        String color,

        @NotNull(message = "isCommon is required")
        Boolean isCommon
) {
}
