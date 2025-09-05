package com.example.StudyNotionBackend.Controller;

import com.example.StudyNotionBackend.DTOS.CategoryNameResponse;
import com.example.StudyNotionBackend.DTOS.CategoryPageDetailsResponse;
import com.example.StudyNotionBackend.DTOS.CategoryReq;
import com.example.StudyNotionBackend.Service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class CategoryController {
    @Autowired
    CategoryService categoryService;

    @PostMapping("/Admin/createCategory")
    public ResponseEntity<String> createCategory(@Valid @RequestBody CategoryReq req){
        categoryService.createCategory(req);
        return ResponseEntity.status(HttpStatus.OK).body("Category Created Successfully");
    }

    @GetMapping("/fetchCategory")
    public ResponseEntity<List<CategoryNameResponse>> fetchCategory(){
       List<CategoryNameResponse> categories= categoryService.fetchCategory();
       return ResponseEntity.status(HttpStatus.OK).body(categories);
    }

    @GetMapping("/getCategoryPageDetails/{id}")
    public ResponseEntity<CategoryPageDetailsResponse> fetchCategoryPageDetails(@PathVariable int id){
        CategoryPageDetailsResponse obj = categoryService.getCategoryPageDetails(id);
        return ResponseEntity.status(HttpStatus.OK).body(obj);
    }
}
