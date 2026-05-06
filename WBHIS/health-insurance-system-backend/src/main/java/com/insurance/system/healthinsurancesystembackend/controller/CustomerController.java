package com.insurance.system.healthinsurancesystembackend.controller;

import com.insurance.system.healthinsurancesystembackend.entity.Claim;
import com.insurance.system.healthinsurancesystembackend.entity.CustomerPolicy;
import com.insurance.system.healthinsurancesystembackend.entity.Policy;
import com.insurance.system.healthinsurancesystembackend.entity.User;
import com.insurance.system.healthinsurancesystembackend.repository.ClaimRepository;
import com.insurance.system.healthinsurancesystembackend.repository.CustomerPolicyRepository;
import com.insurance.system.healthinsurancesystembackend.repository.PolicyRepository;
import com.insurance.system.healthinsurancesystembackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {
    @Autowired
    private CustomerPolicyRepository customerPolicyRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PolicyRepository policyRepository;
    @Autowired
    private ClaimRepository claimRepository;

    // --- METHODS FOR CLAIMS (UNCHANGED) ---

    @GetMapping("/approved-policies")
    public ResponseEntity<List<CustomerPolicy>> getMyApprovedPolicies(@AuthenticationPrincipal UserDetails userDetails) {
        User applicant = userRepository.findByEmail(userDetails.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
        List<CustomerPolicy> approvedPolicies = customerPolicyRepository.findByApplicantUserID(applicant.getUserID())
                .stream().filter(p -> "APPROVED".equals(p.getStatus())).toList();
        return ResponseEntity.ok(approvedPolicies);
    }

    @PostMapping("/claims")
    public ResponseEntity<?> submitClaim(@RequestBody Map<String, Object> payload, @AuthenticationPrincipal UserDetails userDetails) {
        User applicant = userRepository.findByEmail(userDetails.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
        CustomerPolicy customerPolicy = customerPolicyRepository.findById((Integer) payload.get("customerPolicyId"))
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        BigDecimal claimAmount = new BigDecimal(payload.get("amount").toString());
        if (claimAmount.compareTo(customerPolicy.getCoverageAmount()) > 0) {
            return ResponseEntity.badRequest().body("Claim amount cannot exceed policy coverage amount.");
        }

        Claim newClaim = new Claim();
        newClaim.setClaimName((String) payload.get("claimName"));
        newClaim.setCustomerPolicy(customerPolicy);
        newClaim.setApplicant(applicant);
        newClaim.setAmount(claimAmount);
        newClaim.setReason((String) payload.get("reason"));
        newClaim.setStatus("PENDING");
        newClaim.setSubmittedDate(LocalDateTime.now());

        claimRepository.save(newClaim);
        return ResponseEntity.ok("Claim submitted successfully.");
    }

    @GetMapping("/claims")
    public ResponseEntity<List<Claim>> getMyClaims(@AuthenticationPrincipal UserDetails userDetails) {
        User applicant = userRepository.findByEmail(userDetails.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
        return ResponseEntity.ok(claimRepository.findByApplicantUserID(applicant.getUserID()));
    }

    // --- METHODS FOR POLICIES (applyForPolicy IS UPDATED) ---

    @PostMapping("/policies")
    public ResponseEntity<?> applyForPolicy(@RequestBody Map<String, Object> payload, @AuthenticationPrincipal UserDetails userDetails) {
        User applicant = userRepository.findByEmail(userDetails.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
        Policy policy = policyRepository.findById((Integer) payload.get("policyId")).orElseThrow(() -> new RuntimeException("Policy not found"));

        // --- THIS IS THE UPDATED VALIDATION LOGIC ---
        BigDecimal coverageAmount = new BigDecimal(payload.get("coverage").toString());
        int timePeriod = (Integer) payload.get("timePeriod");

        if (coverageAmount.compareTo(new BigDecimal("100000")) < 0) {
            return ResponseEntity.badRequest().body("Coverage amount must be at least $100,000.");
        }
        if (timePeriod < 12) {
            return ResponseEntity.badRequest().body("Time period must be at least 12 months.");
        }
        // ------------------------------------------

        CustomerPolicy newApplication = new CustomerPolicy();
        newApplication.setApplicant(applicant);
        newApplication.setPolicy(policy);
        newApplication.setCoverageAmount(coverageAmount); // Use the validated amount
        newApplication.setTimePeriodMonths(timePeriod); // Use the validated time period
        newApplication.setStatus("PENDING");
        newApplication.setAppliedDate(LocalDateTime.now());

        customerPolicyRepository.save(newApplication);
        return ResponseEntity.ok("Policy application submitted successfully.");
    }

    @GetMapping("/policies")
    public ResponseEntity<List<CustomerPolicy>> getMyPolicies(@AuthenticationPrincipal UserDetails userDetails) {
        User applicant = userRepository.findByEmail(userDetails.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
        return ResponseEntity.ok(customerPolicyRepository.findByApplicantUserID(applicant.getUserID()));
    }
}