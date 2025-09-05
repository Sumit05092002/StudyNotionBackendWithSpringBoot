package com.example.StudyNotionBackend.DTOS;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginReq {
    @NotBlank(message = "Please provide an EmailId")
    @Email(message = "Please provide a valid EmailId")
    private String email;
    @NotBlank(message = "Password is required")
    private String Password;
}
