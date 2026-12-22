package com.springproject.task_management_spring_boot.tag;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class Tag {

    @Id
    private String tagId;
    private String name;
    private String color;
    private boolean isCommon;

    public Tag() {
    }

    public Tag(String tagId, String name, String color, boolean isCommon) {
        this.tagId = tagId;
        this.name = name;
        this.color = color;
        this.isCommon = isCommon;
    }

    public String getTagId() {
        return tagId;
    }

    public void setTagId(String tagId) {
        this.tagId = tagId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isCommon() {
        return isCommon;
    }

    public void setIsCommon(boolean isCommon) {
        this.isCommon = isCommon;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tag tag = (Tag) o;
        return isCommon == tag.isCommon && Objects.equals(tagId, tag.tagId) && Objects.equals(name, tag.name) && Objects.equals(color, tag.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tagId, name, color, isCommon);
    }
}
