package com.example.StudyNotionBackend.Service;

import com.example.StudyNotionBackend.DTOS.*;
import com.example.StudyNotionBackend.Exception.ProfileAlreadyExistsException;
import com.example.StudyNotionBackend.Exception.ProfileNotFoundException;
import com.example.StudyNotionBackend.Models.*;
import com.example.StudyNotionBackend.Repository.AuthRepo;
import com.example.StudyNotionBackend.Repository.CourseRepo;
import com.example.StudyNotionBackend.Repository.ProfileRepo;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProfileSerivce {

    @Autowired
    ProfileRepo repo;
    @Autowired
    CloudinaryService cs;
    @Autowired
    AuthRepo ar;
    @Autowired
    CourseRepo cr;


    public void createProfile( CreateProfileReq req) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();
        if(user.getProfile()!=null){
            throw new ProfileAlreadyExistsException("profile Already Exists");
        }
        Profile profile = new Profile();
        profile.setUser(user);
        profile.setAge(req.getAge());
        profile.setContactNo(req.getContactNo());
        profile.setGender(req.getGender());
        repo.save(profile);
    }


    public void updateProfile(UpdateProfile req) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();
        Profile fetchedProfile = user.getProfile();
        int profileId = fetchedProfile.getId();
        Profile profile = repo.findById(profileId).orElseThrow(()-> new ProfileNotFoundException("Profile Not found"));
        if(req.getAge()!=null){
            profile.setAge(req.getAge());

        }
        if(req.getContactNo()!=null){
            profile.setContactNo(req.getContactNo());

        }
        if(req.getGender()!=null && !req.getGender().isEmpty()){
            profile.setGender(req.getGender());
        }
        repo.save(profile);
    }


    public FetchProfileResponse fetchProfile() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();

        Profile profile = user.getProfile();
        if(profile == null){
            throw new ProfileNotFoundException("Profile not created");
        }
        FetchProfileResponse obj = new FetchProfileResponse();
        obj.setAge(profile.getAge());
        obj.setGender(profile.getGender());
        obj.setContactNo(profile.getContactNo());
        return obj;
    }

    public void updateProfilePic(UpdateProfilePicReq req) throws IOException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails =(CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();
        String url = cs.uploadFile(req.getPicture());
        user.setImage(url);
        ar.save(user);
    }

    public EntireUserDetails fetchEntireUserDetails() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();
        EntireUserDetails obj = new EntireUserDetails();
        obj.setFirstName(user.getFirstName());
        obj.setLastName(user.getLastName());
        obj.setEmail(user.getEmail());
        obj.setAccountType(user.getAccountType().name());
        if(user.getAccountType() == AccountType.STUDENT){
            List<Course> enrolledCourses = user.getCoursesEnrolled();
            List<CourseResponse> results = new ArrayList<>();
            for(Course c : enrolledCourses){
                CourseResponse cr = new CourseResponse();
                cr.setId(c.getId());
                cr.setName(c.getCourseName());
                cr.setThumbnail(c.getThumbnail());
                cr.setInstructor(c.getInstructor().getFirstName() + " " + c.getInstructor().getLastName());
                cr.setPrice(c.getPrice());
                results.add(cr);
            }
            obj.setCoursesEnrolled(results);
        }else if(user.getAccountType() == AccountType.INSTRUCTOR){
            List<Course> createdCourse = user.getCoursesCreated();
            List<CourseResponse> results = new ArrayList<>();
            for(Course c: createdCourse){
                CourseResponse cr = new CourseResponse();
                cr.setId(c.getId());
                cr.setName(c.getCourseName());
                cr.setThumbnail(c.getThumbnail());
                cr.setInstructor(c.getInstructor().getFirstName() + " " + c.getInstructor().getLastName());
                cr.setPrice(c.getPrice());
                results.add(cr);
                obj.setCoursesCreated(results);
            }
        }
        Profile profile = user.getProfile();
        FetchProfileResponse fp = new FetchProfileResponse();
        fp.setAge(profile.getAge());
        fp.setGender(profile.getGender());
        fp.setContactNo(profile.getContactNo());
        obj.setProfile(fp);
        obj.setImage(user.getImage());
        return obj;
    }

    public List<CourseResponse> fetchEnrolledCourses() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();
        List<Course> enrolledCourses = user.getCoursesEnrolled();
        List<CourseResponse> result = new ArrayList<>();
        for(Course c: enrolledCourses){
            CourseResponse cr = new CourseResponse();
            cr.setId(c.getId());
            cr.setName(c.getCourseName());
            cr.setThumbnail(c.getThumbnail());
            cr.setInstructor(c.getInstructor().getFirstName() + " " + c.getInstructor().getLastName());
            cr.setPrice(c.getPrice());
            result.add(cr);
        }
        return result;
    }

    public InstructorDashboard fetchStats() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();

        List<Course> createdCourses = user.getCoursesCreated();
        List<CourseData> result = new ArrayList<>();
        for(Course c : createdCourses){
            CourseData obj = new CourseData();
            obj.setCourseId(c.getId());
            obj.setCourseName(c.getCourseName());
            obj.setCourseDescription(c.getDescription());
            obj.setNoOfStudents(c.getStudentsEnrolled().size());
            obj.setRevenueGenerated((c.getStudentsEnrolled().size()) * c.getPrice());
            result.add(obj);
        }
        InstructorDashboard IDA = new InstructorDashboard();
        IDA.setCourseDataList(result);
        return IDA;
    }

    @Transactional
    public void deleteUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();
       if(user.getAccountType() == AccountType.STUDENT){
        List<Course> coursesEnrolled = user.getCoursesEnrolled();

        for(Course c : coursesEnrolled) {
            c.getStudentsEnrolled().remove(user);
            cr.save(c);
        }
       }

        ar.delete(user);
    }
}
