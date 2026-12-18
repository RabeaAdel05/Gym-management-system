package com.gym.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTrainerRequest(

        @NotBlank(message = "name is required")
        @Size(max = 30, message = "name must be at most 30 characters")
        String name,
        @NotBlank(message = "speciality is required")
        @Size(max = 50, message = "speciality must be at most 50 characters")
        String specialty
) {
}
