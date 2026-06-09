package com.student.controller;

import com.student.model.StudentModel;
import com.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repo;

    @PostMapping("/register")
    public String registerStudent(@RequestBody StudentModel student){
        repo.save(student);
        return "Student saved successfully";
    }

    @GetMapping("/all")
    public List<StudentModel> getAllStudents(){
        return repo.findAll();
    }
}
