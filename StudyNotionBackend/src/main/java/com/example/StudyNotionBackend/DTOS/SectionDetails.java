package com.example.StudyNotionBackend.DTOS;

import lombok.Data;

import java.util.List;

@Data
public class SectionDetails {
    private int id;
    private String title;
    private String description;
    private List<SubsectionDetails> subsections;
}
