package com.gym.repo;

import com.gym.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MemberRepo extends JpaRepository<Member,Long> {
    long countByTrainer_Id(Long trainerId);
    boolean existsByPhone(String phone);
    boolean existsByPhoneAndIdNot(String phone, Long id);
    List<Member> findByTrainer_Id(Long trainerId);
    boolean existsByTrainer_Id(Long trainerId);
}
