package com.example.StudyNotionBackend.DTOS;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OTPReq {
    @NotBlank(message = "Please Provide EmailID")
    @Email(message = "Please provide a valid EmailId")
    private String Email;
    @NotBlank(message = "Please Provide OTP")
    private String OTP;
}
