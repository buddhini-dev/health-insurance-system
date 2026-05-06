package com.insurance.system.healthinsurancesystembackend.repository;

import com.insurance.system.healthinsurancesystembackend.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyRepository extends JpaRepository<Policy, Integer> {
}