package com.insurance.system.healthinsurancesystembackend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Policies")
@Data
public class Policy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PolicyID")
    private int policyID;

    @Column(name = "PolicyName", nullable = false, unique = true)
    private String policyName;

    @Column(name = "Category", nullable = false)
    private String category;

    @Column(name = "Description")
    private String description;
}