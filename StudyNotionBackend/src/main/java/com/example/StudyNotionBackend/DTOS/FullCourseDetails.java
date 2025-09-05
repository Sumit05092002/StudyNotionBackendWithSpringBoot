package com.example.StudyNotionBackend.DTOS;

import com.example.StudyNotionBackend.Models.Section;
import lombok.Data;

import java.util.List;

@Data
public class FullCourseDetails {
    private int id;
    private String CourseName;
    private String CourseDescription;
    private String CourseLearning;
    private InstructorDetails Instructor;
    private String thumbnail;
    private List<SectionDetails> sections;
    private List<ReviewDetails> reviews;
    private CategoryDetails category;
    private int price;

}
