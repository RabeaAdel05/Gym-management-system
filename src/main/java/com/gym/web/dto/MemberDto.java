package com.gym.web.dto;

import com.gym.model.Trainer;

public record MemberDto(
        Long id,
        String name,
        String phone,
        Long trainerId
) {
}
