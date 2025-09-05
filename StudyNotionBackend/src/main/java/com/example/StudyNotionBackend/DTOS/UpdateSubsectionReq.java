package com.example.StudyNotionBackend.DTOS;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class UpdateSubsectionReq {
    private String title;
    private String description;
    private MultipartFile thumbnail;
    private Integer sectionId;
    private MultipartFile video;
}
