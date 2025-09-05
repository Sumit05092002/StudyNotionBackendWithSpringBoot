package com.example.StudyNotionBackend.DTOS;

import lombok.Data;

@Data
public class UpdateSectionReq {
    private String name;
    private String description;
    private Integer courseId;
}
