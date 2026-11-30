package org.example.tenday3globalerrorhandlers.controller;

import org.example.tenday3globalerrorhandlers.exception.ResourceNotFoundException;
import org.example.tenday3globalerrorhandlers.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {

        if (id == 1) {
            return new Student(1, "Rahul");
        }

        throw new ResourceNotFoundException(
                "Student not found with ID: " + id);
    }

    @GetMapping("/error")
    public Map<String, String> testError() {
        throw new RuntimeException("This is a test exception");
    }
}