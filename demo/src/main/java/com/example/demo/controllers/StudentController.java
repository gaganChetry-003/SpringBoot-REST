package com.example.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Student;
import com.example.demo.services.StudentService;



@RestController
@RequestMapping("/student")

public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service)
    {
        this.service=service;
    }
    
    @PostMapping
    public Student createStudent(@RequestBody Student student)
    {

        System.out.println("in create student function");
        return service.saveStudent(student);

    }
    @GetMapping
    public List<Student> getAllStudents(){
        return service.getAllStudents();
    }
    
}
