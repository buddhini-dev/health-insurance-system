package com.insurance.system.healthinsurancesystembackend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "CustomerPolicies")
@Data
public class CustomerPolicy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CustomerPolicyID")
    private int customerPolicyID;

    @ManyToOne
    @JoinColumn(name = "PolicyID")
    private Policy policy;

    @ManyToOne
    @JoinColumn(name = "ApplicantID")
    private User applicant;

    @Column(name = "CoverageAmount", nullable = false)
    private BigDecimal coverageAmount;

    @Column(name = "TimePeriodMonths", nullable = false)
    private int timePeriodMonths;

    @Column(name = "Status", nullable = false)
    private String status;

    @Column(name = "AppliedDate")
    private LocalDateTime appliedDate;

    @Column(name = "PaymentTimes", nullable = false)
    private int paymentTimes;
}