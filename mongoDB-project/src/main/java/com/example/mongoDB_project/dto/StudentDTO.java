package com.example.mongoDB_project.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Setter
@Getter
public class StudentDTO {
    @Id
    private  Long id;
    private String name;
    private Long degree;
}
