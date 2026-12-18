package com.gym.serviec;

import com.gym.exception.TrainerHasMembersException;
import com.gym.exception.TrainerNotFoundException;
import com.gym.model.Member;
import com.gym.model.Trainer;
import com.gym.repo.MemberRepo;
import com.gym.repo.TrainerRepo;
import com.gym.web.dto.CreateTrainerRequest;
import com.gym.web.dto.MemberDto;
import com.gym.web.dto.TrainerDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TrainerService {
    private final TrainerRepo trainerRepo;
    private final MemberRepo memberRepo;

    public TrainerService(TrainerRepo trainerRepo, MemberRepo memberRepo) {
        this.trainerRepo = trainerRepo;
        this.memberRepo = memberRepo;
    }

    /// get by id
    public TrainerDto getById(Long id) {
        return toDto(getTrainer(id));
    }

    /// get all
    /*public List<TrainerDto> findAll() {
        List<TrainerDto> result = new ArrayList<>();
        for (Trainer event : trainerRepo.findAll()) {
            result.add(toDto(event));
        }
        return result;
    }*/
    public List<TrainerDto> findAll() {
        return trainerRepo.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    /// Create
    public TrainerDto create(CreateTrainerRequest request) {
        Trainer trainer = new Trainer(
                request.name(),
                request.specialty()
        );
        Trainer saved = trainerRepo.save(trainer);

        return toDto(saved);
    }
    /// Update
    public TrainerDto update(Long id, CreateTrainerRequest request) {

      Trainer trainer =getTrainer(id);

        /*if (!trainer.getName().equalsIgnoreCase(request.name()) && trainerRepo.existsByNameIgnoreCase(request.name())) {
            throw new DuplicateTitleException(request.name());
        }*/

         trainer.setName(request.name());
         trainer.setSpecialty(request.specialty());

        return toDto(trainerRepo.save(trainer));
    }

    /// delete
    public void delete(Long id) {
        ///
        if (memberRepo.existsByTrainer_Id(id)) {
            throw new TrainerHasMembersException(id);
        }

        if (!trainerRepo.existsById(id)) {
            throw new TrainerNotFoundException(id);
        }
        trainerRepo.deleteById(id);
    }


    /// Get All Members By Trainer
    public List<MemberDto> getMembers(Long trainerId) {

        if (!trainerRepo.existsById(trainerId)) {
            throw new TrainerNotFoundException(trainerId);
        }

        return memberRepo.findByTrainer_Id(trainerId)
                .stream()
                .map(this::toDto)
                .toList();
    }
    private Trainer getTrainer(Long id) {
        Optional<Trainer> trainer = this.trainerRepo.findById(id);
        if (trainer.isEmpty()) {
            throw new TrainerNotFoundException(id);
        }
        return trainer.get();
    }

    private TrainerDto toDto(Trainer trainer) {
        return new TrainerDto(trainer.getId(), trainer.getName(), trainer.getSpecialty());
    }
    private MemberDto toDto(Member member) {
        return new MemberDto(
                member.getId(),
                member.getName(),
                member.getPhone(),
                member.getTrainer().getId()
        );
    }

}
