package com.gym.web.dto;

import jakarta.validation.constraints.*;

public record CreatePlanRequest(
        @NotBlank(message = "name is required")
        @Size(max = 30, message = "name must be at most 30 characters")
        String name,

        @Min(value = 1, message = "Months must be at least 1")
        @Max(value = 12, message = "Months must not exceed 12")
        int months,

        @Positive(message = "Price must be greater than zero")
        int price
) {
}
