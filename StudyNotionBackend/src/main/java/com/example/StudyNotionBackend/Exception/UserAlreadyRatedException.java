package com.example.StudyNotionBackend.Exception;

public class UserAlreadyRatedException extends RuntimeException {
  public UserAlreadyRatedException(String message) {
    super(message);
  }
}
