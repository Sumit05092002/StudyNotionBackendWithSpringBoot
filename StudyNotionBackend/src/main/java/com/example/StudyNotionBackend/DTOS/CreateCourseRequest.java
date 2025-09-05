package com.example.StudyNotionBackend.DTOS;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class CreateCourseRequest {
    @NotBlank(message = "Course name is required")
    private String name;
    @NotBlank(message = "Course description is required")
    private String description;
    @NotBlank(message = "Learning is required")
    private String learning;
    @NotNull(message = "Thumbnail is required")
    private MultipartFile thumbnail;
    @NotNull(message = "Please Specify the category")
    private Integer categoryId;
    @NotNull(message = "please specify the price")
    private Integer price;
}
