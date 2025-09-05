package com.example.StudyNotionBackend.Controller;

import com.example.StudyNotionBackend.DTOS.CreateSubsectionReq;
import com.example.StudyNotionBackend.DTOS.UpdateSubsectionReq;
import com.example.StudyNotionBackend.Service.SubsectionService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1")
public class SubsectionController {
    @Autowired
    SubsectionService ss;
    @PostMapping("/Instructor/createSubsection")
    public ResponseEntity<String> createSubsection(@Valid @RequestBody CreateSubsectionReq req) throws IOException {
        ss.createSubsection(req);
        return ResponseEntity.status(HttpStatus.OK).body("Subsection created successfully");
    }

    @PutMapping("/Instructor/updateSubsection/{id}")
    public ResponseEntity<String> updateSubsection(@PathVariable  int id , @RequestBody UpdateSubsectionReq req) throws IOException {
        ss.updateSubsection(id,req);
        return ResponseEntity.status(HttpStatus.OK).body("Subsection updated successfully");
    }

    @DeleteMapping("/Instructor/deleteSubsection/{id}")
    public ResponseEntity<String> deleteSubsection(@PathVariable int id){
        ss.deleteSubsection(id);
        return ResponseEntity.status(HttpStatus.OK).body("Subsection deleted successfully");
    }
}
