package com.example.StudyNotionBackend.Controller;

import com.example.StudyNotionBackend.DTOS.CourseResponse;
import com.example.StudyNotionBackend.DTOS.CreateCourseRequest;
import com.example.StudyNotionBackend.DTOS.FullCourseDetails;
import com.example.StudyNotionBackend.DTOS.UpdateCourse;
import com.example.StudyNotionBackend.Models.CustomUserDetails;
import com.example.StudyNotionBackend.Models.Users;
import com.example.StudyNotionBackend.Service.CourseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class CourseController {

    @Autowired
    CourseService cs;

    @PostMapping("/Instructor/createCourse")
    public ResponseEntity<String>  createCourse(@Valid @RequestBody CreateCourseRequest req) throws IOException {
        cs.createCourse(req);
        return ResponseEntity.status(HttpStatus.OK).body("Course Created Successfully");
    }

    @GetMapping("/fetchAllCourses")
    public ResponseEntity<List<CourseResponse>> fetchAllCourses(){
        List<CourseResponse> result = cs.fetchAllCourses();
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/viewCourseDetails/{id}")
    public ResponseEntity<FullCourseDetails> fetchCourseDetails(@PathVariable int id){
        FullCourseDetails obj = cs.getFullCourseDetails(id);
        return ResponseEntity.status(HttpStatus.OK).body(obj);
    }

    @GetMapping("/Instructor/FetchCoursesByInstructor")
    public ResponseEntity<List<CourseResponse>> fetchCourseByInstructor(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        Users user = customUserDetails.getUser();
        int id = user.getId();
        List<CourseResponse> result = cs.fetchCourseByInstructor(id);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PutMapping("/Instructor/UpdateCourse/{id}")
    public ResponseEntity<String> updateCourse( @PathVariable int id,@RequestBody UpdateCourse req) throws IOException {
        cs.updateCourse(id,req);
        return ResponseEntity.status(HttpStatus.OK).body("Course Updated Successfully");
    }

    @DeleteMapping("/Instructor/deleteCourse/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable int id){
        cs.deleteCourse(id);
        return ResponseEntity.status(HttpStatus.OK).body("Course Deleted Successfully");
    }


}
