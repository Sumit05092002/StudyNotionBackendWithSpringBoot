package com.example.StudyNotionBackend.DTOS;

import lombok.Data;

@Data
public class InstructorDetails {
    private int id;
    private String FirstName;
    private String LastName;
    private String Email;
    private ProfileDetails profile;
}
