package com.springproject.task_management_spring_boot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("tag")
public class TagController {
    @GetMapping
    public List<Tag> getTags(){
        return List.of(
                new Tag(
                        "1",
                        "frontend",
                        "red",
                        true
                ),
                new Tag(
                        "2",
                        "backend",
                        "blue",
                        true
                )
        );
    }
}
