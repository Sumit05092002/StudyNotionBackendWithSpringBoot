package com.example.StudyNotionBackend.DTOS;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateReviewReq {
    @NotNull(message = "Course ID is required")
    private Integer courseId;
    @NotBlank(message = "Please provide your review")
    private String review;
    @NotBlank(message = "Please Rate the course")
    private String rating;
}
