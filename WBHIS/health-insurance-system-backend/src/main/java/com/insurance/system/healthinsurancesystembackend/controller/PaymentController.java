package com.insurance.system.healthinsurancesystembackend.controller;

import com.insurance.system.healthinsurancesystembackend.entity.CustomerPolicy;
import com.insurance.system.healthinsurancesystembackend.entity.PaymentHistory;
import com.insurance.system.healthinsurancesystembackend.entity.User;
import com.insurance.system.healthinsurancesystembackend.repository.CustomerPolicyRepository;
import com.insurance.system.healthinsurancesystembackend.repository.PaymentHistoryRepository;
import com.insurance.system.healthinsurancesystembackend.repository.UserRepository;
import com.stripe.Stripe;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Value("${stripe.secret.key}")
    private String secretKey;

    @PostConstruct
    public void init() {
        Stripe.apiKey = secretKey;
    }

    @Autowired
    private CustomerPolicyRepository customerPolicyRepository;
    @Autowired
    private PaymentHistoryRepository paymentHistoryRepository;
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/create-payment-intent")
    public ResponseEntity<Map<String, String>> createPaymentIntent(@RequestBody Map<String, Object> payload) {
        CustomerPolicy policy = customerPolicyRepository.findById((Integer) payload.get("customerPolicyId"))
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        // Calculate monthly amount: (coverage / 1000) * 0.3
        BigDecimal monthlyPayment = policy.getCoverageAmount().divide(new BigDecimal(1000)).multiply(new BigDecimal("0.3"));
        long amountInCents = monthlyPayment.multiply(new BigDecimal(100)).longValue();

        try {
            PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                    .setAmount(amountInCents)
                    .setCurrency("usd") // Change this to your desired currency
                    .build();

            PaymentIntent paymentIntent = PaymentIntent.create(params);

            Map<String, String> responseData = new HashMap<>();
            responseData.put("clientSecret", paymentIntent.getClientSecret());
            return ResponseEntity.ok(responseData);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/record-success")
    public ResponseEntity<?> recordSuccessfulPayment(@RequestBody Map<String, Object> payload, @AuthenticationPrincipal UserDetails userDetails) {
        int customerPolicyId = (Integer) payload.get("customerPolicyId");
        String chargeId = (String) payload.get("chargeId");

        CustomerPolicy policy = customerPolicyRepository.findById(customerPolicyId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        User applicant = userRepository.findByEmail(userDetails.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));

        // Update payment times
        policy.setPaymentTimes(policy.getPaymentTimes() + 1);
        if (policy.getPaymentTimes() >= policy.getTimePeriodMonths()) {
            // Here you might want to change the policy status itself, e.g., to "COMPLETED"
        }
        customerPolicyRepository.save(policy);

        // Create a log in payment history
        PaymentHistory paymentLog = new PaymentHistory();
        paymentLog.setCustomerPolicy(policy);
        paymentLog.setApplicant(applicant);
        paymentLog.setStripeChargeID(chargeId);
        // Recalculate monthly amount to log it
        BigDecimal monthlyPayment = policy.getCoverageAmount().divide(new BigDecimal(1000)).multiply(new BigDecimal("0.3"));
        paymentLog.setAmountPaid(monthlyPayment);
        paymentLog.setPaymentDate(LocalDateTime.now());
        paymentHistoryRepository.save(paymentLog);

        return ResponseEntity.ok("Payment recorded successfully.");
    }
}