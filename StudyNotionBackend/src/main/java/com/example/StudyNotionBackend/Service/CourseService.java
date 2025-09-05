package com.example.StudyNotionBackend.Service;

import com.example.StudyNotionBackend.DTOS.*;
import com.example.StudyNotionBackend.Exception.CategoryNotFound;
import com.example.StudyNotionBackend.Exception.CourseNotFoundException;
import com.example.StudyNotionBackend.Exception.UserNotFoundException;
import com.example.StudyNotionBackend.Models.*;
import com.example.StudyNotionBackend.Repository.AuthRepo;
import com.example.StudyNotionBackend.Repository.CategoryRepo;
import com.example.StudyNotionBackend.Repository.CourseRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo repo;
    @Autowired
    CategoryRepo cr;
    @Autowired
    CloudinaryService cs;
    @Autowired
    AuthRepo ar;

    public void createCourse( CreateCourseRequest req) throws IOException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails)auth.getPrincipal();
        Users instructor = customUserDetails.getUser();

        if(instructor == null){
            throw new UserNotFoundException("User not found");
        }
        int instructorId = instructor.getId();

        Category category=cr.findById(req.getCategoryId()).orElse(null);
        if(category == null){
            throw new CategoryNotFound("Category Not found");
        }
        Course course = new Course();
        course.setCourseName(req.getName());
        course.setDescription(req.getDescription());
        course.setLearning(req.getLearning());
        course.setPrice(req.getPrice());
        course.setInstructor(instructor);
        course.setCategory(category);
        String thumbnailUrl = cs.uploadFile(req.getThumbnail());
        course.setThumbnail(thumbnailUrl);
        repo.save(course);
    }

    public List<CourseResponse> fetchAllCourses() {
        List<Course> courses = repo.findAll();
        List<CourseResponse> result = new ArrayList<>();
        for( Course c : courses){
            CourseResponse obj = new CourseResponse();
            obj.setId(c.getId());
            obj.setName(c.getCourseName());
            obj.setThumbnail(c.getThumbnail());
            obj.setDescription(c.getDescription());
            obj.setPrice(c.getPrice());
            obj.setInstructor(c.getInstructor().getFirstName()+" "+c.getInstructor().getLastName());
            result.add(obj);
        }
        return result;
    }

    public FullCourseDetails getFullCourseDetails(int id) {
        Course course = repo.findById(id).orElse(null);
        if(course == null){
            throw new CourseNotFoundException("Course Not Found");
        }

        FullCourseDetails obj = new FullCourseDetails();
        obj.setId(course.getId());
        obj.setCourseName(course.getCourseName());
        obj.setCourseDescription(course.getDescription());
        obj.setCourseLearning(course.getLearning());

        Users instructor = course.getInstructor();
        InstructorDetails trainer = new InstructorDetails();
        trainer.setId(instructor.getId());
        trainer.setFirstName(instructor.getFirstName());
        trainer.setLastName(instructor.getLastName());
        trainer.setEmail(instructor.getEmail());

        ProfileDetails pd = new ProfileDetails();
        Profile p = instructor.getProfile();
        pd.setId(p.getId());
        pd.setContactNo(p.getContactNo());

        trainer.setProfile(pd);
        obj.setInstructor(trainer);

        List<Section> sections = course.getSections();
        List<SectionDetails> sectiondetails = new ArrayList<>();
        for(Section s: sections){
            SectionDetails sd = new SectionDetails();
            sd.setId(s.getId());
            sd.setTitle(s.getTitle());
            sd.setDescription(s.getDescription());
            List<Subsection> subsections = s.getSubsections();
            List<SubsectionDetails> subsectiondetails = new ArrayList<>();
            for(Subsection sb : subsections){
                SubsectionDetails sbd = new SubsectionDetails();
                sbd.setId(sb.getId());
                sbd.setTitle(sb.getTitle());
                sbd.setDescription(sb.getDescription());
                sbd.setThumbnail(sb.getThumbnail());
                sbd.setUrl(sb.getUrl());
                subsectiondetails.add(sbd);
            }
            sd.setSubsections(subsectiondetails);
            sectiondetails.add(sd);
        }
        obj.setSections(sectiondetails);
        obj.setThumbnail(course.getThumbnail());
        obj.setPrice(course.getPrice());
        List<Reviews> reviews = course.getReviews();
        List<ReviewDetails> reviewdetails = new ArrayList<>();
        for(Reviews r : reviews){
            ReviewDetails rd = new ReviewDetails();
            rd.setId(r.getId());
            rd.setUserName(r.getUser().getFirstName()+" "+r.getUser().getLastName());
            rd.setReview(r.getReview());
            rd.setRating(r.getRating());
            reviewdetails.add(rd);
        }
        obj.setReviews(reviewdetails);
        Category category = course.getCategory();
        CategoryDetails cd = new CategoryDetails();
        cd.setId(category.getId());
        cd.setName(category.getName());
        cd.setDescription(category.getDescription());
        obj.setCategory(cd);

        return obj;
    }


    public List<CourseResponse> fetchCourseByInstructor(int id) {
        List<Course> courses = repo.findCourseByInstructorId(id);
        List<CourseResponse> result = new ArrayList<>();
        for(Course c: courses){
            CourseResponse cr = new CourseResponse();
            cr.setId(c.getId());
            cr.setName(c.getCourseName());
            cr.setDescription(c.getDescription());
            cr.setThumbnail(c.getThumbnail());
            cr.setPrice(c.getPrice());
            cr.setInstructor(c.getInstructor().getFirstName()+" "+c.getInstructor().getLastName());
            result.add(cr);
        }
        return result;
    }

    public void updateCourse(int id, UpdateCourse req) throws IOException {
        Course course = repo.findById(id).orElseThrow(()->  new CourseNotFoundException("Course not found"));
        if(req.getCourseName()!=null && !req.getCourseName().isEmpty()){
            course.setCourseName(req.getCourseName());
        }
        if(req.getCourseDescription()!=null && !req.getCourseDescription().isEmpty()){
            course.setDescription(req.getCourseDescription());
        }
        if(req.getCourseLearning()!=null && !req.getCourseLearning().isEmpty()){
            course.setLearning(req.getCourseLearning());
        }
        if(req.getPrice()!=null ){
            course.setPrice(req.getPrice());
        }
        if(req.getThumbnail()!=null && !req.getThumbnail().isEmpty()){
            String thumbnail = cs.uploadFile(req.getThumbnail());
            course.setThumbnail(thumbnail);
        }
        if(req.getCategoryId()!=null){
            Category category = cr.findById(req.getCategoryId()).orElseThrow(()->  new CategoryNotFound("Category not found"));

            course.setCategory(category);
        }
        repo.save(course);
    }

    public void deleteCourse(int id) {
        Course course = repo.findById(id).orElseThrow(()-> new CourseNotFoundException("Course not found"));

        List<Users> studentsEnrolled = course.getStudentsEnrolled();
        for(Users student : studentsEnrolled){
            student.getCoursesEnrolled().remove(course);
            ar.save(student);
        }

        repo.delete(course);

    }
}
