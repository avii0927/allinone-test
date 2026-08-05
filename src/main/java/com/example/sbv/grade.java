package com.example.sbv;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "grade10")
@NoArgsConstructor
@AllArgsConstructor

public class grade {
    @Id
    private String indexno;
    private String name;
    private LocalDate dob;
    private double gpa;
    
}
