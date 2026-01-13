package com.example.demo.services;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

import com.example.demo.entities.Student;
import com.example.demo.exceptions.DuplicateExceptionHandler;
import com.example.demo.repositories.StudentRepository;

@Service
public class StudentService{
    private final StudentRepository repository;

    public StudentService(StudentRepository repository)
    {

        this.repository=repository;
    }

    public Student saveStudent(Student student)
    {

    // if(repository.existsByRoll(student.getRoll()))
    // {
    //     throw new RuntimeErrorException(null,"Roll number already exists");
    // }
    if(repository.existsByRoll(student.getRoll()))
    {
        throw new DuplicateExceptionHandler("Already a Student exists with same Roll");
    }
        return repository.save(student);
    }
    public List<Student>getAllStudents()
    {
        return repository.findAll();
    }
   
}
