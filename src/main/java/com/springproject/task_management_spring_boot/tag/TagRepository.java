package com.springproject.task_management_spring_boot.tag;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TagRepository extends JpaRepository<Tag, String> {

    @Query(value = "SELECT nextval('tag_tag_id_seq')::text", nativeQuery = true)
    String nextTagId();
}
