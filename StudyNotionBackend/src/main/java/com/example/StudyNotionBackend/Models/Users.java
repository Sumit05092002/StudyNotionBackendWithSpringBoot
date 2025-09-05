package com.example.StudyNotionBackend.Models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Data
@Entity
public class Users{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String FirstName;
    private String LastName;
    private String email;
    private String Password;
    private String ConfirmPassword;
    @Enumerated(EnumType.STRING)
    private AccountType accountType;
    @ManyToMany
    @JoinTable(
            name = "Student_Course",
            joinColumns = @JoinColumn(name = "Student_Id"),
            inverseJoinColumns = @JoinColumn(name = "Course_Id")
    )
    private List<Course> coursesEnrolled;
    @OneToMany(mappedBy = "instructor",cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Course> CoursesCreated;
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Profile profile;
    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Reviews> reviews;
    private String OTP;
    private LocalDateTime OTPGeneratedAt;
    private Boolean isEnabled = false;
    private String image;
    private Date PasswordUpdatedAt;
    private String resetPasswordToken;
    private LocalDateTime tokenExpiryTime;
}