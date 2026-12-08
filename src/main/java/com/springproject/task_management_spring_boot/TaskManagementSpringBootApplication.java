package com.springproject.task_management_spring_boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class TaskManagementSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaskManagementSpringBootApplication.class, args);
	}

	@GetMapping
	public String helloWorld(){
		return "Hello World Spring Boot";
	}

}
