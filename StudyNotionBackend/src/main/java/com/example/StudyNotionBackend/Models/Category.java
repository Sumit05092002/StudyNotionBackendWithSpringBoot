package com.example.StudyNotionBackend.Models;


import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
@Data
@Entity
public class Category{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(unique = true,nullable = false)
    private String name;
    private String description;
    @OneToMany(mappedBy = "category",cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Course> courses;
}