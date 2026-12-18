package com.gym.repo;

import com.gym.model.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface SubscriptionRepo extends JpaRepository<Subscription,Long> {

    boolean existsByMember_IdAndEndsOnGreaterThanEqual(
            Long memberId,
            LocalDate date
    );

    boolean existsByMember_IdAndEndsOnGreaterThanEqualAndIdNot(
            Long memberId,
            LocalDate date,
            Long subscriptionId
    );

    List<Subscription> findByMember_Id(Long memberId);
}
