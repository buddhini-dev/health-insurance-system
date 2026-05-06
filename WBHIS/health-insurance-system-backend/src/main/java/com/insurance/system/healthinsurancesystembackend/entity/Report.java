package com.insurance.system.healthinsurancesystembackend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "Reports")
@Data
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ReportID")
    private int reportID;

    @Column(name = "ReportName", nullable = false)
    private String reportName;

    @Column(name = "ReportType", nullable = false)
    private String reportType;

    @Column(name = "CreatedDate")
    private LocalDateTime createdDate;
}