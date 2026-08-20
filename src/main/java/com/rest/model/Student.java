package com.rest.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
@Entity
public class Student {
    @Id
    private int rollno;
    private String name;
    private double marks;
}
