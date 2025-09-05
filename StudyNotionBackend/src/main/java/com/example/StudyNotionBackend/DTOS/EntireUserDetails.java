package com.example.StudyNotionBackend.DTOS;

import lombok.Data;

import java.util.List;

@Data
public class EntireUserDetails {
    private String firstName;
    private String lastName;
    private String email;
    private String accountType;
    private List<CourseResponse> coursesEnrolled;
    private List<CourseResponse> coursesCreated;
    private FetchProfileResponse profile;
    private String image;
}
