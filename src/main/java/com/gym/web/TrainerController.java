package com.gym.web;

import com.gym.serviec.TrainerService;
import com.gym.web.dto.CreateTrainerRequest;
import com.gym.web.dto.MemberDto;
import com.gym.web.dto.TrainerDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/trainers")
public class TrainerController {

    private final TrainerService service;

    public TrainerController(TrainerService service) {
        this.service = service;
    }

    @GetMapping
    public List<TrainerDto> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public TrainerDto findById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<TrainerDto> create(
            @Valid @RequestBody CreateTrainerRequest request) {

        TrainerDto created = service.create(request);

        return ResponseEntity
                .created(URI.create("/api/trainers/" + created.id()))
                .body(created);
    }

    @PutMapping("/{id}")
    public TrainerDto update(
            @PathVariable Long id,
            @Valid @RequestBody CreateTrainerRequest request) {

        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/{id}/members")
    public List<MemberDto> getMembers(@PathVariable Long id) {
        return service.getMembers(id);
    }
}