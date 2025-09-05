package com.example.StudyNotionBackend.Service;

import com.example.StudyNotionBackend.DTOS.LoginReq;
import com.example.StudyNotionBackend.DTOS.OTPReq;
import com.example.StudyNotionBackend.DTOS.SignUpReq;
import com.example.StudyNotionBackend.DTOS.UserResponse;
import com.example.StudyNotionBackend.Exception.PasswordUnmatchedException;
import com.example.StudyNotionBackend.Exception.UserAlreadyExistsException;
import com.example.StudyNotionBackend.Exception.UserNotFoundException;
import com.example.StudyNotionBackend.JWT.JWTService;
import com.example.StudyNotionBackend.Models.CustomUserDetails;
import com.example.StudyNotionBackend.Models.Profile;
import com.example.StudyNotionBackend.Models.Users;
import com.example.StudyNotionBackend.Repository.AuthRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class AuthService {

    @Autowired
    AuthRepo repo;
    @Autowired
    BCryptPasswordEncoder encoder;
    @Autowired
    OTPService ots;
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JWTService jService;
    public void signup( SignUpReq req) {
        if (repo.findByEmail(req.getEmail()).isPresent()) {
            //fetching the user details from the database from the email
            Users user = repo.findByEmail(req.getEmail()).orElseThrow(()-> new UserNotFoundException("User not found"));
            //checking if the user's account is active or not
            if(user.getIsEnabled()){
                throw new UserAlreadyExistsException("User is already registered and verified");
            }
            if(req.getPassword() != req.getConfirmPassword()){
                throw new PasswordUnmatchedException("Password and ConfirmPassword does not match");
            }
            //Updating the Users details
            user.setFirstName(req.getFirstName());
            user.setLastName(req.getLastName());
            user.setPassword(encoder.encode(req.getPassword()));
            user.setConfirmPassword(encoder.encode(req.getConfirmPassword()));
            user.setAccountType(req.getAccountType());
            user.setOTPGeneratedAt(LocalDateTime.now());
            String OTP = generateOTP();
            user.setOTP(OTP);
            //send the otp to Users email
            ots.sendOTP(OTP,req.getEmail());
            //saving the user in the database
            repo.save(user);

        }else{
            //creating user object and injecting the information
            Users user = new Users();
            user.setEmail(req.getEmail());
            user.setFirstName(req.getFirstName());
            user.setLastName(req.getLastName());
            user.setPassword(encoder.encode(req.getPassword()));
            user.setConfirmPassword(encoder.encode(req.getConfirmPassword()));
            user.setOTPGeneratedAt(LocalDateTime.now());
            //Generating the OTP
            String OTP = generateOTP();
            user.setOTP(OTP);
            //send the OTP to users email
            ots.sendOTP(OTP,req.getEmail());
            //save the entry into the database
            repo.save(user);

        }
    }

    private String generateOTP() {
        SecureRandom random = new SecureRandom();
        int OTP = random.nextInt(900000)+100000;
        return String.valueOf(OTP);
    }


    public void verifyOTP( OTPReq req) {
        //Fetch the user from the Db
        Users user = repo.findByEmail(req.getEmail()).orElseThrow(()->new UserNotFoundException("User not found"));
        if(user != null){
            //check if the OTP is expired or not
            if(user.getOTPGeneratedAt().isBefore(LocalDateTime.now().minusMinutes(10))){
                throw new RuntimeException("OTP is Expired");
            }
            //check if the OTP given matches the OTP stored in the database
            if(req.getOTP().equals(user.getOTP())){
                user.setIsEnabled(true);
                user.setOTP(null);
                repo.save(user);
            }else{
                throw new BadCredentialsException("OTP Invalid");
            }
        }else{
            //If user is null then throwing exception
            throw new UserNotFoundException("User not found Please register first then verify");
        }
    }

    public UserResponse login(LoginReq req) {
        //Authenticating the user using authentication Manager
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(),req.getPassword()));
        //Fetching the user from the custom user details
         CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
         Users user = customUserDetails.getUser();
         //checking if the user is logging in without verification
         if(user.getIsEnabled() == false){
             throw new BadCredentialsException("Account is not activated yet. Please verify your Email to get your account activated");
         }
         //Generating the token
         String token = jService.generateToken(user);
         //Creating the response
        UserResponse response = new UserResponse();
        response.setToken(token);
        response.setEmail(user.getEmail());
        response.setId(user.getId());
        //returning the response
        return response;
    }
}
