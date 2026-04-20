package com.example.mongoDB_project.repository;

import com.example.mongoDB_project.dto.StudentDTO;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends MongoRepository<StudentDTO, Long> { }
