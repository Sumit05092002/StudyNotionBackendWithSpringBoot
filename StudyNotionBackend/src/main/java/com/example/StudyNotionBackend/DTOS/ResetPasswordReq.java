package com.example.StudyNotionBackend.DTOS;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ResetPasswordReq {
    @NotBlank(message = "Please provide the EmailId associated with your account")
    @Email(message = "PLease provide a valid EmailId")
    private String email;
}
