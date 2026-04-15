package com.deepskyn.subscriptionservice.controller;

import com.deepskyn.subscriptionservice.entity.Subscription;
import com.deepskyn.subscriptionservice.repository.SubscriptionRepository;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {

    private final SubscriptionRepository repository;
    private final UserClient userClient;

    // ✅ UN SEUL constructeur
    public SubscriptionController(SubscriptionRepository repository, UserClient userClient) {
        this.repository = repository;
        this.userClient = userClient;
    }

    // =========================
    // 1) Create Subscription
    // =========================
    @PostMapping
    public Subscription create(@RequestBody Subscription subscription) {
        subscription.setStartDate(LocalDate.now());
        return repository.save(subscription);
    }

    // =========================
    // 2) Get All Subscriptions
    // =========================
    @GetMapping
    public List<Subscription> getAll() {
        return repository.findAll();
    }

    // =========================
    // 3) Get Subscription by userId (UUID String)
    // =========================
    @GetMapping("/user/{userId}")
    public ResponseEntity<Subscription> getByUserId(@PathVariable String userId) {
        return repository.findByUserId(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // =========================
    // 4) Get Subscription + User (Feign)
    // =========================
    @GetMapping("/user/{userId}/details")
    public ResponseEntity<?> getSubscriptionWithUser(@PathVariable String userId) {

        Subscription sub = repository.findByUserId(userId).orElse(null);
        if (sub == null) {
            return ResponseEntity.notFound().build();
        }

        // Call user-service via Eureka + Feign
        UserDto user = userClient.getUserById(userId);

        return ResponseEntity.ok(new SubscriptionWithUser(sub, user));
    }

    // =========================
    // DTO réponse
    // =========================
    public static class SubscriptionWithUser {
        public Subscription subscription;
        public UserDto user;

        public SubscriptionWithUser(Subscription subscription, UserDto user) {
            this.subscription = subscription;
            this.user = user;
        }
    }

    // =========================
    // Feign Client (User Service)
    // =========================

}