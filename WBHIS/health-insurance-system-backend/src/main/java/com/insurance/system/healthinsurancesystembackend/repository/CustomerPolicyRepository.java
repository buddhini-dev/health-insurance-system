package com.insurance.system.healthinsurancesystembackend.repository;

import com.insurance.system.healthinsurancesystembackend.entity.CustomerPolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CustomerPolicyRepository extends JpaRepository<CustomerPolicy, Integer> {
    List<CustomerPolicy> findByApplicantUserID(Integer userId);
    List<CustomerPolicy> findByStatus(String status);
}