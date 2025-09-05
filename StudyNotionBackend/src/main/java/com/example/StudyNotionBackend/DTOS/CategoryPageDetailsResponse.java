package com.example.StudyNotionBackend.DTOS;

import lombok.Data;

import java.util.List;

@Data
public class CategoryPageDetailsResponse {
    private int Id;
    private String Name;
    private String Description;
    private List<CourseResponse> courses;
}
