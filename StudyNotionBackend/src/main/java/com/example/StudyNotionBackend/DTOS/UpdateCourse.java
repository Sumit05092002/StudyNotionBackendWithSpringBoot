package com.example.StudyNotionBackend.DTOS;

import com.example.StudyNotionBackend.Models.Category;
import jakarta.mail.Multipart;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class UpdateCourse {
    private String courseName;
    private String courseDescription;
    private String courseLearning;
    private Integer price;
    private MultipartFile thumbnail;
    private Integer categoryId;
}
