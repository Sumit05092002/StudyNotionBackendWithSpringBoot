package com.example.StudyNotionBackend.Controller;

import com.example.StudyNotionBackend.DTOS.CreateSectionReq;
import com.example.StudyNotionBackend.DTOS.UpdateSectionReq;
import com.example.StudyNotionBackend.Service.SectionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class SectionController {
    @Autowired
    SectionService ss;

    @PostMapping("/Instructor/createSection")
    public ResponseEntity<String> createSection(@Valid @RequestBody CreateSectionReq req){
        ss.createSection(req);
        return ResponseEntity.status(HttpStatus.OK).body("Section created successfully");
    }
    @PutMapping("/Instructor/updateSection/{id}")
    public ResponseEntity<String> updateSection(@PathVariable int id, @RequestBody UpdateSectionReq req){
        ss.updateSection(id,req);
        return ResponseEntity.status(HttpStatus.OK).body("Section updated successfully");
    }

    @DeleteMapping("/Instructor/deleteSection/{id}")
    public ResponseEntity<String> deleteSection(@PathVariable int id){
        ss.deleteSection(id);
        return ResponseEntity.status(HttpStatus.OK).body("Section deleted successfully");
    }

}
