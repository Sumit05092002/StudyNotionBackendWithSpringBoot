package com.example.StudyNotionBackend.Controller;

import com.example.StudyNotionBackend.DTOS.AverageRatingResponse;
import com.example.StudyNotionBackend.DTOS.CreateReviewReq;
import com.example.StudyNotionBackend.Service.ReviewService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class ReviewAndRatingController {
    @Autowired
    ReviewService rs;
    @PostMapping("/Student/createReview")
    public ResponseEntity<String> createReview(@Valid @RequestBody CreateReviewReq req){
         rs.createReview(req);
         return ResponseEntity.status(HttpStatus.OK).body("Course reviewed Successfully");
    }

    @GetMapping("/getAverageRating/{id}")
    public ResponseEntity<AverageRatingResponse> getAverageRating(@PathVariable int id){
        AverageRatingResponse result = rs.getAverageRating(id);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
}
