package com.example.StudyNotionBackend.Controller;

import com.example.StudyNotionBackend.DTOS.ResetPasswordReq;
import com.example.StudyNotionBackend.DTOS.VerifyResetPasswordReq;
import com.example.StudyNotionBackend.Service.ResetPasswordService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ResetPasswordController {
    @Autowired
    ResetPasswordService service;
    @PostMapping("/generateResetPasswordToken")
    public ResponseEntity<String> generateResetPasswordToken(@Valid  @RequestBody ResetPasswordReq req){
        service.generateResetPasswordToken(req);
        return ResponseEntity.status(HttpStatus.OK).body("ResetPasswordLink sent to your Email Id. You can reset your password by clicking on the link provided you in the Email");
    }

    @GetMapping("/verifyResetPasswordToken")
    public ResponseEntity<String> verifyResetPasswordToken(@Valid @RequestBody VerifyResetPasswordReq req ,@RequestParam("token") String token){
        service.verifyResetPasswordToken(req,token);
        return ResponseEntity.status(HttpStatus.OK).body("Password Reset Successful");

    }
}
