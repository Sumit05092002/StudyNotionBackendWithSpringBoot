package com.example.StudyNotionBackend.Exception;

public class PaymentInvalidException extends RuntimeException {
    public PaymentInvalidException(String message) {
        super(message);
    }
}
