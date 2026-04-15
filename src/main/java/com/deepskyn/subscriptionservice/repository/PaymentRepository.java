package com.deepskyn.subscriptionservice.repository;

import com.deepskyn.subscriptionservice.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, String> {
}