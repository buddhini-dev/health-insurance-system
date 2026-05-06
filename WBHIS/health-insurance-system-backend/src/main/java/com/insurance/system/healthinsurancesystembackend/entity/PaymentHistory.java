package com.insurance.system.healthinsurancesystembackend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "PaymentHistory")
@Data
public class PaymentHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PaymentID")
    private int paymentID;

    @ManyToOne
    @JoinColumn(name = "CustomerPolicyID")
    private CustomerPolicy customerPolicy;

    @ManyToOne
    @JoinColumn(name = "ApplicantID")
    private User applicant;

    @Column(name = "AmountPaid", nullable = false)
    private BigDecimal amountPaid;

    @Column(name = "StripeChargeID", nullable = false)
    private String stripeChargeID;

    @Column(name = "PaymentDate")
    private LocalDateTime paymentDate;
}