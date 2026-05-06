package com.insurance.system.healthinsurancesystembackend.repository;

import com.insurance.system.healthinsurancesystembackend.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClaimRepository extends JpaRepository<Claim, Integer> {
    List<Claim> findByApplicantUserID(Integer userId);
    List<Claim> findByStatus(String status);
    List<Claim> findByStatusIn(List<String> statuses);
}