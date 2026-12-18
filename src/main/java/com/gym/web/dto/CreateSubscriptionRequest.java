package com.gym.web.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateSubscriptionRequest(
        @NotNull(message = "Member ID is required")
        Long memberId,

        @NotNull(message = "Plan ID is required")
        Long planId
) {
}
