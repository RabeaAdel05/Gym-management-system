
package com.gym.serviec;

import com.gym.exception.ActiveSubscriptionException;
import com.gym.exception.MemberNotFoundException;
import com.gym.exception.SubscriptionNotFoundException;
import com.gym.model.Member;
import com.gym.model.Plan;
import com.gym.model.Subscription;
import com.gym.repo.MemberRepo;
import com.gym.repo.PlanRepo;
import com.gym.repo.SubscriptionRepo;
import com.gym.web.dto.CreateSubscriptionRequest;
import com.gym.web.dto.SubscriptionDto;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SubscriptionService {

    private final SubscriptionRepo subscriptionRepo;
    private final MemberRepo memberRepo;
    private final PlanRepo planRepo;

    public SubscriptionService(
            SubscriptionRepo subscriptionRepo,
            MemberRepo memberRepo,
            PlanRepo planRepo) {

        this.subscriptionRepo = subscriptionRepo;
        this.memberRepo = memberRepo;
        this.planRepo = planRepo;
    }

    // get by id
    public SubscriptionDto getById(Long id) {
        return toDto(getSubscription(id));
    }

    // get all
    public List<SubscriptionDto> findAll() {
        return subscriptionRepo.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // create
    public SubscriptionDto create(CreateSubscriptionRequest request) {

        Member member = getMember(request.memberId());

        Plan plan = getPlan(request.planId());

        checkActiveSubscription(member.getId());

        LocalDate startsOn = LocalDate.now();

        LocalDate endsOn = startsOn
                .plusMonths(plan.getMonths())
                .minusDays(1);

        Subscription subscription = new Subscription(
                member,
                plan,
                startsOn,
                endsOn
        );

        return toDto(subscriptionRepo.save(subscription));
    }

    // delete
    public void delete(Long id) {

        if (!subscriptionRepo.existsById(id)) {
            throw new SubscriptionNotFoundException(id);
        }

        subscriptionRepo.deleteById(id);
    }


    /// Get All Subscriptions By Member
    public List<SubscriptionDto> getByMemberId(Long memberId) {

        if (!memberRepo.existsById(memberId)) {
            throw new MemberNotFoundException(memberId);
        }

        return subscriptionRepo.findByMember_Id(memberId)
                .stream()
                .map(this::toDto)
                .toList();
    }

    /// ////////////////////////
    // check active subscription
    private void checkActiveSubscription(Long memberId) {

        if (subscriptionRepo
                .existsByMember_IdAndEndsOnGreaterThanEqual(
                        memberId,
                        LocalDate.now())) {

            throw new ActiveSubscriptionException(memberId);
        }
    }

    // check active subscription when updating
    private void checkActiveSubscriptionForUpdate(
            Long memberId,
            Long subscriptionId) {

        if (subscriptionRepo
                .existsByMember_IdAndEndsOnGreaterThanEqualAndIdNot(
                        memberId,
                        LocalDate.now(),
                        subscriptionId)) {

            throw new ActiveSubscriptionException(memberId);
        }
    }

    private Subscription getSubscription(Long id) {

        return subscriptionRepo.findById(id)
                .orElseThrow(() ->
                        new SubscriptionNotFoundException(id));
    }

    private Member getMember(Long id) {

        Optional<Member> member = memberRepo.findById(id);

        if (member.isEmpty()) {
            throw new SubscriptionNotFoundException(id);
        }

        return member.get();
    }

    private Plan getPlan(Long id) {
        Optional<Plan> plan = this.planRepo.findById(id);
        if (plan.isEmpty()) {
            throw new SubscriptionNotFoundException(id);
        }
        return plan.get();
    }

    private SubscriptionDto toDto(Subscription subscription) {
        LocalDate today = LocalDate.now();
        LocalDate endsOn = subscription.getEndsOn();

        long remainingDays = Math.max(
                0,
                ChronoUnit.DAYS.between(today, endsOn)
        );

        long remainingMonths = 0;

        if (endsOn.isAfter(today)) {

            remainingMonths = ChronoUnit.MONTHS.between(
                    today,
                    endsOn
            );

            if (today.plusMonths(remainingMonths).isBefore(endsOn)) {
                remainingMonths++;
            }
        }

        return new SubscriptionDto(
                subscription.getId(),
                subscription.getStartsOn(),
                endsOn,
                subscription.getPlan().getId(),
                subscription.getMember().getId(),
                remainingMonths,
                remainingDays
        );
    }
}
