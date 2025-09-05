package com.example.StudyNotionBackend.DTOS;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class CreateSubsectionReq {
    @NotBlank(message = "Title is required")
    private String title;
    @NotBlank(message = "Description is required")
    private String description;
    @NotNull(message = "Thumbnail is required")
    private MultipartFile thumbnail;
    @NotNull(message = "Section Id is required")
    private Integer sectionId;
    @NotNull(message = "Video is required")
    private MultipartFile video;
}
