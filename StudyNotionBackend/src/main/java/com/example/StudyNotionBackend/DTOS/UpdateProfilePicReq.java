package com.example.StudyNotionBackend.DTOS;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class UpdateProfilePicReq {
    @NotNull(message = "Picture is required")
    private MultipartFile picture;
}
