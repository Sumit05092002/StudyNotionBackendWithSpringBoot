package com.example.StudyNotionBackend.Exception;

public class PasswordUnmatchedException extends RuntimeException {
    public PasswordUnmatchedException(String message) {
        super(message);
    }
}
