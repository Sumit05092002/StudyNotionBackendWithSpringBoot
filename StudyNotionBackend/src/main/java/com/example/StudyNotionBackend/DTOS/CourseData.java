package com.example.StudyNotionBackend.DTOS;

import lombok.Data;

@Data
public class CourseData {
    private int courseId;
    private String courseName;
    private String courseDescription;
    private int noOfStudents;
    private int revenueGenerated;
}
