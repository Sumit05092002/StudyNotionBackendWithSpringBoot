package com.example.StudyNotionBackend.Repository;

import com.example.StudyNotionBackend.Models.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReviewRepo extends JpaRepository<Reviews,Integer> {
    @Query("select r.Rating from Reviews r where r.course.id = :id")
    List<String> fetchRating(@Param("id") int id);

    boolean existsByCourseIdAndUserId(int courseId , int userId);
}
