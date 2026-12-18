
package com.gym.web;

import com.gym.serviec.MemberService;
import com.gym.serviec.SubscriptionService;
import com.gym.web.dto.CreateMemberRequest;
import com.gym.web.dto.MemberDto;
import com.gym.web.dto.SubscriptionDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService service;
    private final SubscriptionService subscriptionService;

    public MemberController(MemberService service, SubscriptionService subscriptionService) {
        this.service = service;
        this.subscriptionService = subscriptionService;
    }

    @GetMapping
    public List<MemberDto> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public MemberDto findById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<MemberDto> create(
            @Valid @RequestBody CreateMemberRequest request) {

        MemberDto created = service.create(request);

        return ResponseEntity
                .created(URI.create("/api/members/" + created.id()))
                .body(created);
    }

    @PutMapping("/{id}")
    public MemberDto update(
            @PathVariable Long id,
            @Valid @RequestBody CreateMemberRequest request) {

        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    ///
    @PutMapping("/{id}/trainer")
    public MemberDto changeTrainer(
            @PathVariable Long id,
            @RequestParam Long trainerId) {

        return service.changeTrainer(id, trainerId);
    }

    @GetMapping("/{id}/subscriptions")
    public List<SubscriptionDto> getSubscriptions(@PathVariable Long id) {
        return subscriptionService.getByMemberId(id);
    }

}
