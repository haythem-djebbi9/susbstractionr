package com.deepskyn.subscriptionservice.controller;

import com.deepskyn.subscriptionservice.entity.Payment;
import com.deepskyn.subscriptionservice.entity.Subscription;
import com.deepskyn.subscriptionservice.repository.PaymentRepository;
import com.deepskyn.subscriptionservice.repository.SubscriptionRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentRepository paymentRepo;
    private final SubscriptionRepository subscriptionRepo;

    public PaymentController(PaymentRepository paymentRepo, SubscriptionRepository subscriptionRepo) {
        this.paymentRepo = paymentRepo;
        this.subscriptionRepo = subscriptionRepo;
    }

    @PostMapping
    public Payment pay(@RequestBody Payment payment) {

        // 1) set createdAt + status (نخليوها SUCCESS للتجربة)
        payment.setCreatedAt(LocalDateTime.now());
        if (payment.getStatus() == null) {
            payment.setStatus("SUCCESS");
        }

        // 2) save payment
        Payment savedPayment = paymentRepo.save(payment);

        // 3) if SUCCESS => upgrade subscription to PREMIUM
        if ("SUCCESS".equalsIgnoreCase(savedPayment.getStatus())) {

            Subscription sub = subscriptionRepo.findByUserId(savedPayment.getUserId())
                    .orElseGet(() -> {
                        Subscription s = new Subscription();
                        s.setUserId(savedPayment.getUserId());
                        return s;
                    });

            sub.setType("PREMIUM");
            sub.setStartDate(LocalDate.now());
            sub.setEndDate(LocalDate.now().plusMonths(1)); // Premium شهر كمثال

            subscriptionRepo.save(sub);
        }

        return savedPayment;
    }
}