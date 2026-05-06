package com.insurance.system.healthinsurancesystembackend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Claims")
@Data
public class Claim {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ClaimID")
    private int claimID;

    @Column(name = "ClaimName", nullable = false)
    private String claimName;

    @ManyToOne
    @JoinColumn(name = "CustomerPolicyID")
    private CustomerPolicy customerPolicy;

    @ManyToOne
    @JoinColumn(name = "ApplicantID")
    private User applicant;

    @Column(name = "Amount", nullable = false)
    private BigDecimal amount;

    @Column(name = "Reason")
    private String reason;

    @Column(name = "Status", nullable = false)
    private String status;

    @Column(name = "SubmittedDate")
    private LocalDateTime submittedDate;
}