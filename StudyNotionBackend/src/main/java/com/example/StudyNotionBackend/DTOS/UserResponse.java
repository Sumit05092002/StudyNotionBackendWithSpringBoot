package com.example.StudyNotionBackend.DTOS;

import lombok.Data;

@Data
public class UserResponse {
    private String token;
    private String email;
    private int id;
}
