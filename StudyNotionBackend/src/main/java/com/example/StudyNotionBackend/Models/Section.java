package com.example.StudyNotionBackend.Models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
@Data
@Entity
public class Section{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String Title;
    private String Description;
    @ManyToOne
    private Course course;
    @OneToMany(mappedBy = "section",cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Subsection> subsections;
}