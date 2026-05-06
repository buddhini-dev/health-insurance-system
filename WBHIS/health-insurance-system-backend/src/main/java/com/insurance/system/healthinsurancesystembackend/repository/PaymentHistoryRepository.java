package com.insurance.system.healthinsurancesystembackend.repository;

import com.insurance.system.healthinsurancesystembackend.entity.PaymentHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentHistoryRepository extends JpaRepository<PaymentHistory, Integer> {}