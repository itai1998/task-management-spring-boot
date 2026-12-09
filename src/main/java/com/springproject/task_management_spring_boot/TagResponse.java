package com.springproject.task_management_spring_boot;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TagResponse(
        @JsonProperty("tag_id") String id,
        String name,
        String color,
        @JsonProperty("is_common") boolean isCommon
) {
    public static TagResponse from(Tag tag) {
        return new TagResponse(tag.getTag_id(), tag.getName(), tag.getColor(), tag.isIs_common());
    }
}
