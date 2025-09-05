package com.example.StudyNotionBackend.DTOS;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryReq {
    @NotBlank(message = "Name is required")
    private String Name;
    @NotBlank(message = "Description is required")
    private String Description;
}
