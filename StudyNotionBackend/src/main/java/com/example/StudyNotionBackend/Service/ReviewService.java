package com.example.StudyNotionBackend.Service;

import com.example.StudyNotionBackend.DTOS.AverageRatingResponse;
import com.example.StudyNotionBackend.DTOS.CreateReviewReq;
import com.example.StudyNotionBackend.Exception.CourseNotFoundException;
import com.example.StudyNotionBackend.Exception.InvalidRatingException;
import com.example.StudyNotionBackend.Exception.UserAlreadyRatedException;
import com.example.StudyNotionBackend.Exception.UserNotEnrolledException;
import com.example.StudyNotionBackend.Models.Course;
import com.example.StudyNotionBackend.Models.CustomUserDetails;
import com.example.StudyNotionBackend.Models.Reviews;
import com.example.StudyNotionBackend.Models.Users;
import com.example.StudyNotionBackend.Repository.CourseRepo;
import com.example.StudyNotionBackend.Repository.ReviewRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    @Autowired
    ReviewRepo repo;
    @Autowired
    CourseRepo cr;

    public void createReview( CreateReviewReq req) {
        Course course = cr.findById(req.getCourseId()).orElseThrow(()->new CourseNotFoundException("Course not found"));

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();

        List<Users> studentsEnrolled = cr.fetchStudentsEnrolled(req.getCourseId());
        boolean isEnrolled = studentsEnrolled.stream().anyMatch(u->u.getId()==user.getId());
        boolean alreadyRated = repo.existsByCourseIdAndUserId(course.getId(),user.getId());
        if(alreadyRated){
            throw new UserAlreadyRatedException("you have already reviewed this course");
        }
        if(isEnrolled){
            Reviews review = new Reviews();
            review.setReview(req.getReview());
            int rating;
            try{
                 rating = Integer.parseInt(req.getRating());
            }catch(NumberFormatException e){
                throw new InvalidRatingException("Please enter a valid rating no");
            }

            review.setRating(String.valueOf(rating));
            review.setCourse(course);
            review.setUser(user);
            repo.save(review);
        }else{
            throw new UserNotEnrolledException("User is not enrolled in the course");
        }

    }

    public AverageRatingResponse getAverageRating(int id) {
        List<String> ratings = repo.fetchRating(id);
        Course course = cr.findById(id).orElseThrow(()->new CourseNotFoundException("Course Not Found"));
        AverageRatingResponse obj = new AverageRatingResponse();
        obj.setCourseName(course.getCourseName());
        obj.setCourseId(course.getId());
        if(ratings.isEmpty()){
            obj.setAverageRating(0.0);
        }else{
            double averageRating = ratings.stream().mapToDouble(r->Double.parseDouble(r)).average().orElse(0.0);
            obj.setAverageRating(averageRating);
        }
        return obj;
    }
}
