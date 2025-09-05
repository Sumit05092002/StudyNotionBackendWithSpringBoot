package com.example.StudyNotionBackend.DTOS;

import lombok.Data;

import java.util.List;

@Data
public class InstructorDashboard {
    List<CourseData> courseDataList;
}
