package com.gym.serviec;

import com.gym.exception.DuplicateNameException;
import com.gym.exception.DuplicateTitleException;
import com.gym.exception.PlanNotFoundException;
import com.gym.model.Plan;
import com.gym.repo.PlanRepo;
import com.gym.web.dto.CreatePlanRequest;
import com.gym.web.dto.PlanDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PlanService {

    private final PlanRepo planRepo;

    public PlanService(PlanRepo planRepo) {
        this.planRepo = planRepo;
    }

    /// get by id
    public PlanDto getById(Long id) {
        return toDto(getPlan(id));
    }

    /// get all
    public List<PlanDto> findAll() {
        return planRepo.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    /// create
    public PlanDto create(CreatePlanRequest request) {
        if (planRepo.existsByNameIgnoreCase(request.name())) {
            throw new DuplicateNameException(request.name());
        }
        Plan plan = new Plan(
                request.name(),
                request.months(),
                request.price()
        );
        Plan saved = planRepo.save(plan);

        return toDto(saved);
    }


    /// Update
    public PlanDto update(Long id, CreatePlanRequest request) {
        Plan plan =getPlan(id);
        if (!plan.getName().equalsIgnoreCase(request.name()) && planRepo.existsByNameIgnoreCase(request.name())) {
            throw new DuplicateTitleException(request.name());
        }

        plan.setName(request.name());
        plan.setMonths(request.months());
        plan.setPrice(request.price());

        return toDto(planRepo.save(plan));
    }

    /// delete
    public void delete(Long id) {
        if (!planRepo.existsById(id)) {
            throw new PlanNotFoundException(id);
        }
        planRepo.deleteById(id);
    }


    private Plan getPlan(Long id) {
        Optional<Plan> plan = this.planRepo.findById(id);
        if (plan.isEmpty()) {
            throw new PlanNotFoundException(id);
        }
        return plan.get();
    }


    private PlanDto toDto(Plan plan) {
        return new PlanDto(plan.getId(), plan.getName(), plan.getMonths(),plan.getPrice());
    }
}
