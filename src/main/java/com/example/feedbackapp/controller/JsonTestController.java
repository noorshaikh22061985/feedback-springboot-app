package com.example.feedbackapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.feedbackapp.entity.Department;
import com.example.feedbackapp.entity.Employee;
import com.example.feedbackapp.entity.Project;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
public class JsonTestController {

    @Autowired
    private ObjectMapper mapper;

    @GetMapping("/complex-json")
    public String getComplexJson() throws Exception {

        // Create nested objects
        Department dept = new Department(10, "Engineering", "Mumbai");

        List<Project> projectList = List.of(
                new Project(1, "Airline Booking System",
                        List.of("Java", "Spring Boot", "React")),
                new Project(2, "Payment Gateway",
                        List.of("Kafka", "Microservices", "Docker"))
        );

        Employee emp = new Employee(101, "Noor Alam", dept, projectList);

        // Convert to JSON
        String json = mapper.writerWithDefaultPrettyPrinter()
                            .writeValueAsString(emp);

        // Print on console
        System.out.println("Nested JSON:\n" + json);

        return json; // also return JSON response
    }
}