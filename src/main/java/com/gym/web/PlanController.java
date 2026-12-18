
package com.gym.web;

import com.gym.serviec.PlanService;
import com.gym.web.dto.CreatePlanRequest;
import com.gym.web.dto.PlanDto;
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
@RequestMapping("/api/plans")
public class PlanController {

    private final PlanService service;

    public PlanController(PlanService service) {
        this.service = service;
    }

    @GetMapping
    public List<PlanDto> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public PlanDto findById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<PlanDto> create(
            @Valid @RequestBody CreatePlanRequest request) {

        PlanDto created = service.create(request);

        return ResponseEntity
                .created(URI.create("/api/plans/" + created.id()))
                .body(created);
    }

    @PutMapping("/{id}")
    public PlanDto update(
            @PathVariable Long id,
            @Valid @RequestBody CreatePlanRequest request) {

        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
