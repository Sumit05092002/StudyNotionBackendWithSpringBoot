package com.example.StudyNotionBackend.Models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Reviews{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String Review;
    private String Rating;
    @ManyToOne
    private Course course;
    @ManyToOne
    private Users user;
}