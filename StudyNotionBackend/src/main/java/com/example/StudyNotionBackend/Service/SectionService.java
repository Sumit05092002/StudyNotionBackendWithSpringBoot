package com.example.StudyNotionBackend.Service;

import com.example.StudyNotionBackend.DTOS.CreateSectionReq;
import com.example.StudyNotionBackend.DTOS.UpdateSectionReq;
import com.example.StudyNotionBackend.Exception.CourseNotFoundException;
import com.example.StudyNotionBackend.Exception.SectionNotFoundException;
import com.example.StudyNotionBackend.Models.Course;
import com.example.StudyNotionBackend.Models.Section;
import com.example.StudyNotionBackend.Repository.CourseRepo;
import com.example.StudyNotionBackend.Repository.SectionRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SectionService {
    @Autowired
    CourseRepo cr;
    @Autowired
    SectionRepo repo;
    public void createSection( CreateSectionReq req) {
        Course course = cr.findById(req.getCourseId()).orElseThrow(()->new CourseNotFoundException("Course Not Found"));
        Section section = new Section();
        section.setTitle(req.getName());
        section.setDescription(req.getDescription());
        section.setCourse(course);

        repo.save(section);

    }


    public void updateSection(int id, UpdateSectionReq req) {
        Section section = repo.findById(id).orElseThrow(()-> new SectionNotFoundException("Section not found"));
        if(req.getName()!=null && !req.getName().isEmpty()){
            section.setTitle(req.getName());
        }
        if(req.getDescription()!=null && !req.getDescription().isEmpty()){
            section.setDescription(req.getDescription());
        }
        if(req.getCourseId()!=null ){
            Course course = cr.findById(req.getCourseId()).orElseThrow(()-> new CourseNotFoundException("Course not found"));
            section.setCourse(course);
        }
        repo.save(section);
    }

    public void deleteSection(int id) {
        Section section = repo.findById(id).orElseThrow(()-> new SectionNotFoundException("Section not found"));
        repo.delete(section);
    }
}
