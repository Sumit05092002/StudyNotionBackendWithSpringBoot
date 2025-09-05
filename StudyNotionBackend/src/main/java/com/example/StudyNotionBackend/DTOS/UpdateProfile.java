package com.example.StudyNotionBackend.DTOS;

import lombok.Data;

@Data
public class UpdateProfile {
    private Integer age;
    private String gender;
    private Long contactNo;
}
