package com.insurance.system.healthinsurancesystembackend.controller;

import com.insurance.system.healthinsurancesystembackend.entity.Claim;
import com.insurance.system.healthinsurancesystembackend.repository.ClaimRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/claim-processor")
public class ClaimProcessorController {

    @Autowired
    private ClaimRepository claimRepository;

    @GetMapping("/pending-claims")
    public ResponseEntity<List<Claim>> getPendingClaims() {
        return ResponseEntity.ok(claimRepository.findByStatus("PENDING"));
    }

    @GetMapping("/processed-claims")
    public ResponseEntity<List<Claim>> getProcessedClaims() {
        return ResponseEntity.ok(claimRepository.findByStatusIn(List.of("APPROVED", "REJECTED")));
    }

    @PutMapping("/claims/{id}/approve")
    public ResponseEntity<?> approveClaim(@PathVariable Integer id) {
        Claim claim = claimRepository.findById(id).orElseThrow(() -> new RuntimeException("Claim not found"));
        claim.setStatus("APPROVED");
        claimRepository.save(claim);
        return ResponseEntity.ok("Claim approved.");
    }

    @PutMapping("/claims/{id}/reject")
    public ResponseEntity<?> rejectClaim(@PathVariable Integer id) {
        Claim claim = claimRepository.findById(id).orElseThrow(() -> new RuntimeException("Claim not found"));
        claim.setStatus("REJECTED");
        claimRepository.save(claim);
        return ResponseEntity.ok("Claim rejected.");
    }
}