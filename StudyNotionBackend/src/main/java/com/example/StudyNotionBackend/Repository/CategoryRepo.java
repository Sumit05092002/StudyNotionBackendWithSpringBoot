package com.example.StudyNotionBackend.Repository;

import com.example.StudyNotionBackend.Models.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepo extends JpaRepository<Category,Integer> {
    Category findByName(String name);
}
