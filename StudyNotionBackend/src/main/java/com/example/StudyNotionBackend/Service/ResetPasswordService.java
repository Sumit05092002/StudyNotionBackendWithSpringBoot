package com.example.StudyNotionBackend.Service;

import com.example.StudyNotionBackend.DTOS.ResetPasswordReq;
import com.example.StudyNotionBackend.DTOS.VerifyResetPasswordReq;
import com.example.StudyNotionBackend.Exception.InvalidTokenException;
import com.example.StudyNotionBackend.Exception.PasswordUnmatchedException;
import com.example.StudyNotionBackend.Exception.TokenAlreadyExpiredException;
import com.example.StudyNotionBackend.Exception.UserNotFoundException;
import com.example.StudyNotionBackend.Models.Users;
import com.example.StudyNotionBackend.Repository.AuthRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ResetPasswordService {

    @Autowired
    AuthRepo repo;
    @Autowired
    ResetPasswordEmailService rps;
    @Autowired
    BCryptPasswordEncoder encoder;
    public void generateResetPasswordToken(ResetPasswordReq req) {
        Users user = repo.findByEmail(req.getEmail()).orElseThrow(()->new UserNotFoundException("User with the given Email Id does not exist"));

        String token = UUID.randomUUID().toString();
        user.setResetPasswordToken(token);
        user.setTokenExpiryTime(LocalDateTime.now());
        rps.sendResetPasswordEmail(req.getEmail(),token);
        repo.save(user);
    }

    public void verifyResetPasswordToken( VerifyResetPasswordReq req, String token) {
        Users user = repo.findByEmail(req.getEmail()).orElseThrow(()->new UserNotFoundException("User with the given Email Id does not exist"));
        if(req.getPassword() != req.getConfirmPassword()){
            throw new PasswordUnmatchedException("Password and Confirm Password does not match");
        }
        if(user.getTokenExpiryTime().isBefore(LocalDateTime.now().minusMinutes(10))){
            throw new TokenAlreadyExpiredException("Reset Password Token already expired! Please generate a new token");
        }
        if(token.equals(user.getResetPasswordToken()) == false){
            throw new InvalidTokenException("Token is Invalid");
        }
        String encodedPassword = encoder.encode(req.getPassword());
        user.setPassword(encodedPassword);
        user.setConfirmPassword(encodedPassword);
        repo.save(user);


    }
}
