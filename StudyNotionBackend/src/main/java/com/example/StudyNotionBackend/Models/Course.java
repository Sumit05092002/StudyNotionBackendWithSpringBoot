package com.example.StudyNotionBackend.Models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
@Data
@Entity
public class Course{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String courseName;
    private String description;
    private String learning;
    @ManyToOne
    private Users instructor;
    private String thumbnail;
    @OneToMany(mappedBy = "course",cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Section> sections;
    @OneToMany(mappedBy = "course",cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Reviews> reviews;
    @ManyToMany(mappedBy = "coursesEnrolled")
    private List<Users> StudentsEnrolled;
    @ManyToOne
    private Category category;
    private int price;
}