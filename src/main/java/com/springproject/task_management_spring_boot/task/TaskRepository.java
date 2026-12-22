package com.springproject.task_management_spring_boot.task;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TaskRepository extends JpaRepository<Task, String> {

    @Query(value = "SELECT nextval('task_task_id_seq')::text", nativeQuery = true)
    String nextTaskId();
}
