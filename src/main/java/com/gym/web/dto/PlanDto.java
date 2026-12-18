package com.gym.web.dto;

public record PlanDto(
        Long id,
         String name,
         int months,
         int price
) {
}
