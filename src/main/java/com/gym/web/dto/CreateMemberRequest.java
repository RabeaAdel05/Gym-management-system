package com.gym.web.dto;

import com.gym.model.Trainer;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateMemberRequest(
        @NotBlank(message = "name is required")
        @Size(max = 30, message = "name must be at most 30 characters")
        String name,
        @NotBlank(message = "Phone is required")
        @Pattern(
                regexp = "^[0-9]{11}$",
                message = "Phone must be exactly 11 digits"
        )
        String phone,
        @NotNull(message = "Trainer Id is required")
        Long trainerId
) {
}
