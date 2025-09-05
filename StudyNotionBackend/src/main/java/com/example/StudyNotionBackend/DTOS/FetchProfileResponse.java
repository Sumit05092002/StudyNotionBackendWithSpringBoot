package com.example.StudyNotionBackend.DTOS;

import lombok.Data;

@Data
public class FetchProfileResponse {
    private int age;
    private String gender;
    private long contactNo;
}
