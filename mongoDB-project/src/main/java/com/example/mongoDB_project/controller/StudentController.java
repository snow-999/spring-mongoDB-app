package com.example.mongoDB_project.controller;

import com.example.mongoDB_project.dto.StudentDTO;
import com.example.mongoDB_project.service.StudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/web/v1")
public class StudentController {


    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    @PostMapping("/create-student")
    public StudentDTO createStudent(@RequestBody StudentDTO studentDTO) {
        studentService.CreateStudent(studentDTO);
        return studentDTO;
    }
}

