package com.example.StudyNotionBackend.Repository;

import com.example.StudyNotionBackend.Models.Course;
import com.example.StudyNotionBackend.Models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CourseRepo extends JpaRepository<Course,Integer> {
    List<Course> findCourseByInstructorId(int id);

    @Query("select c.StudentsEnrolled from Course c where c.id=:courseId")
    List<Users>  fetchStudentsEnrolled(@Param("courseId") int courseId);
}
