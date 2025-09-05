package com.example.StudyNotionBackend.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class OTPService {
    @Autowired
    JavaMailSender jms;

    public void sendOTP(String OTP , String Email){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(Email);
        message.setSubject("Verify your Account using the given OTP");
        message.setText("OTP for your account activation is: " + OTP);
        jms.send(message);
    }
}
