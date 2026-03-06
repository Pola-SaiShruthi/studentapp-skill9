package com.klh.demo.controller;

import com.klh.demo.exception.StudentNotFoundException;
import com.klh.demo.model.Student;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("Invalid ID format");
        }

        if (id != 101) {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }

        return new Student(101, "Sindhusha", "Computer Science");
    }
}