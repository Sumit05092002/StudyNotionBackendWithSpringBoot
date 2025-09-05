package com.example.StudyNotionBackend.Controller;

import com.example.StudyNotionBackend.DTOS.LoginReq;
import com.example.StudyNotionBackend.DTOS.OTPReq;
import com.example.StudyNotionBackend.DTOS.SignUpReq;
import com.example.StudyNotionBackend.DTOS.UserResponse;
import com.example.StudyNotionBackend.Service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class AuthController {
    @Autowired
    AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<String> signUp(@Valid @RequestBody SignUpReq req){
        authService.signup(req);
        return  ResponseEntity.status(HttpStatus.OK).body("User Registered Successfully.Please Verify your Email to activate your account");
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOTP(@Valid @RequestBody OTPReq req){
        authService.verifyOTP(req);
        return ResponseEntity.status(HttpStatus.OK).body("User verified Successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(@Valid @RequestBody LoginReq req){
        UserResponse response = authService.login(req);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
