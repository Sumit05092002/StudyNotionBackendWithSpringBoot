package com.example.StudyNotionBackend.Exception;

public class UserNotEnrolledException extends RuntimeException {
    public UserNotEnrolledException(String message) {
        super(message);
    }
}
