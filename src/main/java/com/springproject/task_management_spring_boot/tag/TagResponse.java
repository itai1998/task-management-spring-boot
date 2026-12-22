package com.springproject.task_management_spring_boot.tag;

public record TagResponse(
        String tagId,
        String name,
        String color,
        boolean isCommon
) {
    public static TagResponse from(Tag tag) {
        return new TagResponse(tag.getTagId(), tag.getName(), tag.getColor(), tag.isCommon());
    }
}
