package com.springproject.task_management_spring_boot.task;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<TaskResponse> getAllTasks(){
        return taskRepository.findAll().stream().map(TaskResponse::from).toList();
    }

    public TaskResponse getTaskById(String id){
        return TaskResponse.from(findTask(id));
    }

    public TaskResponse insertTask(TaskRequest request){
        Task task = new Task();
        task.setTaskId(taskRepository.nextTaskId());
        task.setCreator(request.editor());
        applyRequest(task, request);
        return TaskResponse.from(taskRepository.save(task));
    }

    public TaskResponse updateTask(String id, TaskRequest request){
        Task task = findTask(id);
        applyRequest(task, request);
        return TaskResponse.from(taskRepository.save(task));
    }

    public void deleteTask(String id){
        taskRepository.delete(findTask(id));
    }

    // Columns are NOT NULL with DB defaults, but JPA inserts explicit values, so defaults are applied here.
    private void applyRequest(Task task, TaskRequest request){
        task.setTaskNo(request.taskNo());
        task.setTitle(request.title());
        task.setDescription(Objects.requireNonNullElse(request.description(), ""));
        task.setNote(Objects.requireNonNullElse(request.note(), ""));
        task.setStatus(Objects.requireNonNullElse(request.status(), 1));
        task.setPriority(Objects.requireNonNullElse(request.priority(), 1));
        task.setAssignee(Objects.requireNonNullElse(request.assignee(), ""));
        task.setCollaborator(new ArrayList<>(Objects.requireNonNullElse(request.collaborator(), List.of())));
        task.setDueDate(request.dueDate());
        task.setLastEditor(request.editor());
    }

    private Task findTask(String id){
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task " + id + " not found"));
    }

}
