package com.insurance.system.healthinsurancesystembackend.controller;

import com.insurance.system.healthinsurancesystembackend.entity.Report;
import com.insurance.system.healthinsurancesystembackend.repository.ReportRepository;
import com.insurance.system.healthinsurancesystembackend.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/operations")
public class OperationsController {

    @Autowired
    private ReportRepository reportRepository;
    @Autowired
    private ReportService reportService;

    @PostMapping("/reports")
    public ResponseEntity<Report> createReportRecord(@RequestBody Report report) {
        report.setCreatedDate(LocalDateTime.now());
        Report savedReport = reportRepository.save(report);
        return ResponseEntity.ok(savedReport);
    }

    @GetMapping("/reports")
    public ResponseEntity<List<Report>> getAllReports() {
        return ResponseEntity.ok(reportRepository.findAll());
    }

    @GetMapping("/reports/{id}/download")
    public ResponseEntity<InputStreamResource> downloadReport(@PathVariable Integer id) {
        Report report = reportRepository.findById(id).orElseThrow(() -> new RuntimeException("Report not found"));
        ByteArrayInputStream pdf = reportService.generatePdfReport(report.getReportType());

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "inline; filename=" + report.getReportName().replaceAll("\\s+", "_") + ".pdf");

        return ResponseEntity
                .ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(pdf));
    }
}