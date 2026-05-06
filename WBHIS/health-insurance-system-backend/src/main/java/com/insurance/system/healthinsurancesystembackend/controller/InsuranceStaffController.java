package com.insurance.system.healthinsurancesystembackend.controller;

import com.insurance.system.healthinsurancesystembackend.entity.CustomerPolicy;
import com.insurance.system.healthinsurancesystembackend.repository.CustomerPolicyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/insurance-staff")
public class InsuranceStaffController {

    @Autowired
    private CustomerPolicyRepository customerPolicyRepository;

    @GetMapping("/pending-policies")
    public ResponseEntity<List<CustomerPolicy>> getPendingPolicies() {
        return ResponseEntity.ok(customerPolicyRepository.findByStatus("PENDING"));
    }

    @PutMapping("/policies/{id}/approve")
    public ResponseEntity<?> approvePolicy(@PathVariable Integer id) {
        CustomerPolicy policy = customerPolicyRepository.findById(id).orElseThrow(() -> new RuntimeException("Application not found"));
        policy.setStatus("APPROVED");
        customerPolicyRepository.save(policy);
        return ResponseEntity.ok("Policy approved.");
    }

    @PutMapping("/policies/{id}/reject")
    public ResponseEntity<?> rejectPolicy(@PathVariable Integer id) {
        CustomerPolicy policy = customerPolicyRepository.findById(id).orElseThrow(() -> new RuntimeException("Application not found"));
        policy.setStatus("REJECTED");
        customerPolicyRepository.save(policy);
        return ResponseEntity.ok("Policy rejected.");
    }
}