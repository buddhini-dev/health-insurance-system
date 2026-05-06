package com.insurance.system.healthinsurancesystembackend.controller;

import com.insurance.system.healthinsurancesystembackend.entity.PaymentHistory;
import com.insurance.system.healthinsurancesystembackend.repository.PaymentHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/finance")
public class FinanceController {

    @Autowired
    private PaymentHistoryRepository paymentHistoryRepository;

    @GetMapping("/payment-history")
    public ResponseEntity<List<PaymentHistory>> getPaymentHistory() {
        return ResponseEntity.ok(paymentHistoryRepository.findAll());
    }
}