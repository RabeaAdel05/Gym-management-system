package com.gym.web.dto;

import java.time.LocalDate;

public record SubscriptionDto(
        Long id,
        LocalDate startsOn,
        LocalDate endsOn,
        Long planId,
        Long memberId,
        Long remainingMonths,
        Long remainingDays
) {
}
