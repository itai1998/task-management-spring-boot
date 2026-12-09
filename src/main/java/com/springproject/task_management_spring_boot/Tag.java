package com.springproject.task_management_spring_boot;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class Tag {

    @Id
    private String tag_id;
    private String name;
    private String color;
    private boolean is_common;

    public Tag() {
    }

    public Tag(String tag_id, String name, String color, boolean is_common) {
        this.tag_id = tag_id;
        this.name = name;
        this.color = color;
        this.is_common = is_common;
    }

    public String getTag_id() {
        return tag_id;
    }

    public void setTag_id(String tag_id) {
        this.tag_id = tag_id;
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

    public boolean isIs_common() {
        return is_common;
    }

    public void setIs_common(boolean is_common) {
        this.is_common = is_common;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tag tag = (Tag) o;
        return is_common == tag.is_common && Objects.equals(tag_id, tag.tag_id) && Objects.equals(name, tag.name) && Objects.equals(color, tag.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tag_id, name, color, is_common);
    }
}
