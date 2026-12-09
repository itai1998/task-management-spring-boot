package com.springproject.task_management_spring_boot;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TagRequest(
        String name,
        String color,
        @JsonProperty("is_common") boolean isCommon
) {
}
