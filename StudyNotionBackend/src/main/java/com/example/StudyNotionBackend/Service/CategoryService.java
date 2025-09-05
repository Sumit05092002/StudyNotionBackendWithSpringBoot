package com.example.StudyNotionBackend.Service;

import com.example.StudyNotionBackend.DTOS.CategoryNameResponse;
import com.example.StudyNotionBackend.DTOS.CategoryPageDetailsResponse;
import com.example.StudyNotionBackend.DTOS.CategoryReq;
import com.example.StudyNotionBackend.DTOS.CourseResponse;
import com.example.StudyNotionBackend.Exception.CategoryNotFound;
import com.example.StudyNotionBackend.Models.Category;
import com.example.StudyNotionBackend.Models.Course;
import com.example.StudyNotionBackend.Models.Users;
import com.example.StudyNotionBackend.Repository.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {
    @Autowired
    CategoryRepo repo;

    public void createCategory( CategoryReq req) {
        Category category = new Category();
        category.setName(req.getName());
        category.setDescription(req.getDescription());
        repo.save(category);
    }


    public List<CategoryNameResponse> fetchCategory() {
        List<Category> categories = repo.findAll();
        List<CategoryNameResponse> ans = new ArrayList<>();
        for(Category c: categories){
            CategoryNameResponse obj = new CategoryNameResponse();
            obj.setId(c.getId());
            obj.setName(c.getName());
            ans.add(obj);
        }
        return ans;
    }

    public CategoryPageDetailsResponse getCategoryPageDetails(int id) {

        Category cat = repo.findById(id).orElse(null);
        if(cat == null){
            throw new CategoryNotFound("Category Does Not Exist");
        }
        CategoryPageDetailsResponse obj = new CategoryPageDetailsResponse();
        obj.setId(cat.getId());
        obj.setName( cat.getName());
        obj.setDescription( cat.getDescription());
        //Fetching the courses from the category
        List<Course> courses = cat.getCourses();
        //Creating a List of Course Response
        List<CourseResponse> courseresponse = new ArrayList<>();
        for(Course c: courses){
            CourseResponse cr = new CourseResponse();
            cr.setId(c.getId());
            cr.setName(c.getCourseName());
            cr.setPrice(c.getPrice());
            cr.setThumbnail(c.getThumbnail());
            cr.setInstructor((c.getInstructor().getFirstName())+" "+(c.getInstructor().getLastName()));
            courseresponse.add(cr);
        }
        //Setting the course Response List into Category Page Details Object
        obj.setCourses(courseresponse);
        return obj;
    }
}
