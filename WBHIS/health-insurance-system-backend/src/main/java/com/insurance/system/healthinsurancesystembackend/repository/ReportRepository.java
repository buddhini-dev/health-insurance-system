package com.insurance.system.healthinsurancesystembackend.repository;

import com.insurance.system.healthinsurancesystembackend.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository extends JpaRepository<Report, Integer> {
}