package com.gym.repo;

import com.gym.model.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PlanRepo extends JpaRepository<Plan,Long> {
    boolean existsByNameIgnoreCase(String name);
}
