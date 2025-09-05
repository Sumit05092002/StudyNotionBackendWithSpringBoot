package com.example.StudyNotionBackend.DTOS;

import lombok.Data;

@Data
public class AverageRatingResponse {
    private String courseName;
    private int courseId;
    private double averageRating;
}
