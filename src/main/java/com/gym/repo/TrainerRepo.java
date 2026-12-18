package com.gym.repo;

import com.gym.model.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TrainerRepo extends JpaRepository<Trainer, Long> {
    boolean existsByNameIgnoreCase(String name);
}
