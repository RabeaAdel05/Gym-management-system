
package com.gym.serviec;


import com.gym.exception.DuplicatePhoneException;
import com.gym.exception.MemberNotFoundException;
import com.gym.model.Member;
import com.gym.model.Trainer;
import com.gym.repo.MemberRepo;
import com.gym.repo.TrainerRepo;
import com.gym.exception.TrainerCapacityException;
import com.gym.web.dto.CreateMemberRequest;
import com.gym.web.dto.MemberDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MemberService {

    private final MemberRepo memberRepo;
    private final TrainerRepo trainerRepo;

    public MemberService(MemberRepo memberRepo, TrainerRepo trainerRepo) {
        this.memberRepo = memberRepo;
        this.trainerRepo = trainerRepo;
    }

    // get by id
    public MemberDto getById(Long id) {
        return toDto(getMember(id));
    }

    // get all
    public List<MemberDto> findAll() {
        return memberRepo.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    /// create
    public MemberDto create(CreateMemberRequest request) {

        Trainer trainer = getTrainer(request.trainerId());

        checkTrainerCapacity(trainer.getId());

        Member member = new Member(
                request.name(),
                request.phone(),
                trainer
        );
        if (memberRepo.existsByPhone(request.phone())) {
            throw new DuplicatePhoneException(request.phone());
        }

        return toDto(memberRepo.save(member));
    }

    // update
    public MemberDto update(Long id, CreateMemberRequest request) {

        Member member = getMember(id);

        Trainer trainer = getTrainer(request.trainerId());

        if (!member.getTrainer().getId().equals(trainer.getId())) {
            checkTrainerCapacity(trainer.getId());
        }

        member.setName(request.name());
        member.setPhone(request.phone());
        member.setTrainer(trainer);
        if (memberRepo.existsByPhoneAndIdNot(request.phone(), id)) {
            throw new DuplicatePhoneException(request.phone());
        }

        return toDto(memberRepo.save(member));
    }

    // delete
    public void delete(Long id) {

        if (!memberRepo.existsById(id)) {
            throw new MemberNotFoundException(id);
        }

        memberRepo.deleteById(id);
    }



    private Member getMember(Long id) {

        Optional<Member> member = memberRepo.findById(id);

        if (member.isEmpty()) {
            throw new MemberNotFoundException(id);
        }

        return member.get();
    }

    /// change trainer
    public MemberDto changeTrainer(Long id, Long trainerId) {

        Member member = getMember(id);

        Trainer trainer = getTrainer(trainerId);

        if (!member.getTrainer().getId().equals(trainerId)) {
            checkTrainerCapacity(trainerId);
        }

        member.setTrainer(trainer);

        return toDto(memberRepo.save(member));
    }


    private void checkTrainerCapacity(Long trainerId) {

        if (memberRepo.countByTrainer_Id(trainerId) >= 10) {
            throw new TrainerCapacityException(trainerId);
        }
    }

     private Trainer getTrainer(Long id) {
        Optional<Trainer> trainer = this.trainerRepo.findById(id);
        if (trainer.isEmpty()) {
            throw new MemberNotFoundException(id);
        }
        return trainer.get();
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
