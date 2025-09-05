package com.example.StudyNotionBackend.DTOS;

import com.example.StudyNotionBackend.Models.Users;
import lombok.Data;

import java.util.List;

@Data
public class CourseResponse {
    private int Id;
    private String Name;
    private String thumbnail;
    private String description;
    private String instructor;
    private int price;
}
