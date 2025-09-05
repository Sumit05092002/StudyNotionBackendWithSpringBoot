package com.example.StudyNotionBackend.Models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Subsection{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String Title;
    private String Description;
    private String thumbnail;
    @ManyToOne
    private Section section;
    private String url;
}