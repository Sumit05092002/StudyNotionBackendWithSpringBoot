package com.example.StudyNotionBackend.DTOS;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class VerifyResetPasswordReq {
    @NotBlank(message = "Please provide your Email Id")
    @Email(message = "Please provide a valid Email Id")
    private String email;
    @NotBlank(message = "Please provide a Password")
    private String password;
    @NotBlank(message = "Please confirm your Password")
    private String confirmPassword;
}
