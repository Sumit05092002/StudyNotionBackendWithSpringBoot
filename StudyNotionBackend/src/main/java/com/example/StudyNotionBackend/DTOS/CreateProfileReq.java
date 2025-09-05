package com.example.StudyNotionBackend.DTOS;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;

@Data
public class CreateProfileReq {
    @NotNull(message = "Please provide your age")
    private Integer age;
    @NotNull(message = "please provide your contactNo")
    private Long contactNo;
    @NotBlank(message = "Please Specify your gender")
    private String gender;

}
