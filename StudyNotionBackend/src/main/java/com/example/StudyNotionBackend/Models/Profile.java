package com.example.StudyNotionBackend.Models;

import jakarta.persistence.*;
import lombok.Data;


import java.util.Date;

@Data
@Entity
public class Profile{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @OneToOne
    private Users user;
    private int age;
    private String Gender;
    private long ContactNo;
}