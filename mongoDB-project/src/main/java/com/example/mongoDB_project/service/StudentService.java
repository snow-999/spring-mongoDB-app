package com.example.mongoDB_project.service;

import com.example.mongoDB_project.dto.StudentDTO;
import com.example.mongoDB_project.repository.StudentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    public void CreateStudent(StudentDTO studentDTO) {
        log.info("Creating student {}", studentDTO);
        studentRepository.save(studentDTO);
    }
}
