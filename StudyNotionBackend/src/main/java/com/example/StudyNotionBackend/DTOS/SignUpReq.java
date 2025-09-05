package com.example.StudyNotionBackend.DTOS;

import com.example.StudyNotionBackend.Models.AccountType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SignUpReq {
    @NotBlank(message = "Please Provide the FirstName")
    private String FirstName;
    @NotBlank(message = "Please provide the LastName")
    private String LastName;
    @NotBlank
    @Email(message = "Please Enter a valid Email Id")
    private String Email;
    @NotBlank(message = "Please Provide the Password")
    private String Password;
    @NotBlank(message = "Please Provide the Confirm Password")
    private String ConfirmPassword;
    @NotNull(message = "Please Provide the account type")
    private AccountType accountType;
}
