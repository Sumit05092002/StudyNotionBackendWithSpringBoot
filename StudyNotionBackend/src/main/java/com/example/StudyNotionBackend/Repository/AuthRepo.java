package com.example.StudyNotionBackend.Repository;

import com.example.StudyNotionBackend.Models.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthRepo extends JpaRepository<Users,Integer> {

    Optional<Users> findByEmail(String Email);
}
