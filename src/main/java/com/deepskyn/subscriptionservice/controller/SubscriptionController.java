package com.deepskyn.subscriptionservice.controller;

import com.deepskyn.subscriptionservice.entity.Subscription;
import com.deepskyn.subscriptionservice.repository.SubscriptionRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {

    private final SubscriptionRepository repository;

    public SubscriptionController(SubscriptionRepository repository) {
        this.repository = repository;
    }

    // Create Subscription
    @PostMapping
    public Subscription create(@RequestBody Subscription subscription) {
        subscription.setStartDate(LocalDate.now());
        return repository.save(subscription);
    }

    // Get All Subscriptions
    @GetMapping
    public List<Subscription> getAll() {
        return repository.findAll();
    }
@GetMapping("/user/{userId}")
public ResponseEntity<Subscription> getByUserId(@PathVariable Long userId) {

    return repository.findByUserId(userId)
            .map(subscription -> ResponseEntity.ok(subscription))
            .orElse(ResponseEntity.notFound().build());
}
}