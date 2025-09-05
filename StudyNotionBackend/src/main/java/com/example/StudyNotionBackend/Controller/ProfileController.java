package com.example.StudyNotionBackend.Controller;

import com.example.StudyNotionBackend.DTOS.*;
import com.example.StudyNotionBackend.Service.ProfileSerivce;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProfileController {
    @Autowired
    ProfileSerivce ps;

    @PostMapping("/createProfile")
    public ResponseEntity<String> createProfile(@Valid @RequestBody CreateProfileReq req){
        ps.createProfile(req);
        return ResponseEntity.status(HttpStatus.OK).body("Profile Created Successfully");
    }

    @PutMapping("/updateProfile")
    public ResponseEntity<String> updateProfile(@RequestBody UpdateProfile req){
        ps.updateProfile(req);
        return ResponseEntity.status(HttpStatus.OK).body("Profile Updated Successfully");
    }

    @GetMapping("/fetchProfile")
    public ResponseEntity<FetchProfileResponse> fetchProfile(){
       FetchProfileResponse obj = ps.fetchProfile();
       return ResponseEntity.status(HttpStatus.OK).body(obj);
    }

    @PostMapping("/updateProfilePicture")
    public ResponseEntity<String> updateProfilePicture(@Valid @RequestBody UpdateProfilePicReq req) throws IOException {
        ps.updateProfilePic(req);
        return ResponseEntity.status(HttpStatus.OK).body("Profile Pic updated successfully");
    }

    @GetMapping("/fetchEntireUserDetails")
    public ResponseEntity<EntireUserDetails> fetchEntireUserDetails(){
        EntireUserDetails obj = ps.fetchEntireUserDetails();
        return ResponseEntity.status(HttpStatus.OK).body(obj);
    }

    @GetMapping("/Student/fetchEnrolledCourses")
    public ResponseEntity<List<CourseResponse>> fetchEnrolledCourses(){
        List<CourseResponse> result = ps.fetchEnrolledCourses();
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/Instructor/fetchStats")
    public ResponseEntity<InstructorDashboard> fetchStats(){
        InstructorDashboard result = ps.fetchStats();
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @DeleteMapping("/deleteAccount")
    public ResponseEntity<String> deleteUser(){
        ps.deleteUser();
        return ResponseEntity.status(HttpStatus.OK).body("Account Deleted successfully");
    }
}
