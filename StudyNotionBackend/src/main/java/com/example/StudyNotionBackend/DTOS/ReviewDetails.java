package com.example.StudyNotionBackend.DTOS;

import lombok.Data;

@Data
public class ReviewDetails {
    private int id;
    private String userName;
    private String review;
    private String rating;
}
