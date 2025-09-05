package com.example.StudyNotionBackend.DTOS;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentRequest {
    @NotNull(message = "Amount is required for order creation")
    private int amount;
    @NotBlank(message = "Please specify the course Id")
    private int CourseId;
}
