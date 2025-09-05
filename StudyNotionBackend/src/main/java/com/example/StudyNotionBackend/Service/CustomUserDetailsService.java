package com.example.StudyNotionBackend.Service;

import com.example.StudyNotionBackend.Models.CustomUserDetails;
import com.example.StudyNotionBackend.Models.Users;
import com.example.StudyNotionBackend.Repository.AuthRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    AuthRepo repo;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Users user = repo.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("User is not registered. Please register then LogIn."));

        CustomUserDetails userDetails = new CustomUserDetails(user);
        return userDetails;
    }
}