package com.example.StudyNotionBackend.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class ResetPasswordEmailService {
    @Autowired
    JavaMailSender jms;
    public void sendResetPasswordEmail(String email,String token){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Reset Password Link");
        String baseUrl = "http://localhost:8080/resetpassword?token=%s";
        String url = String.format(baseUrl,token);
        message.setText("Link for your password reset is: " + url);
        jms.send(message);
    }
}
