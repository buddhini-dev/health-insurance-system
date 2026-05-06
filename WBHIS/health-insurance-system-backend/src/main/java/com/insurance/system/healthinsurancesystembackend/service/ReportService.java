package com.insurance.system.healthinsurancesystembackend.service;

import com.insurance.system.healthinsurancesystembackend.entity.Claim;
import com.insurance.system.healthinsurancesystembackend.entity.CustomerPolicy;
import com.insurance.system.healthinsurancesystembackend.entity.PaymentHistory;
import com.insurance.system.healthinsurancesystembackend.entity.Policy;
import com.insurance.system.healthinsurancesystembackend.entity.User;
import com.insurance.system.healthinsurancesystembackend.repository.*;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.UnitValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ReportService {

    @Autowired private UserRepository userRepository;
    @Autowired private PolicyRepository policyRepository;
    @Autowired private CustomerPolicyRepository customerPolicyRepository;
    @Autowired private ClaimRepository claimRepository;
    @Autowired private PaymentHistoryRepository paymentHistoryRepository;

    public ByteArrayInputStream generatePdfReport(String reportType) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (PdfWriter writer = new PdfWriter(out);
             PdfDocument pdf = new PdfDocument(writer);
             Document document = new Document(pdf)) {

            switch (reportType) {
                case "user details":
                    generateUserDetailsReport(document);
                    break;
                case "policy details":
                    generatePolicyDetailsReport(document);
                    break;
                case "customer policy details":
                    generateCustomerPolicyDetailsReport(document);
                    break;
                case "claim details":
                    generateClaimDetailsReport(document);
                    break;
                case "financial details":
                    generateFinancialDetailsReport(document);
                    break;
                default:
                    document.add(new Paragraph("Invalid Report Type"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ByteArrayInputStream(out.toByteArray());
    }

    private void generateUserDetailsReport(Document document) {
        document.add(new Paragraph("User Details Report").setBold().setFontSize(16));
        Table table = new Table(UnitValue.createPercentArray(new float[]{1, 3, 4, 3}));
        table.setWidth(UnitValue.createPercentValue(100));
        table.addHeaderCell("ID");
        table.addHeaderCell("Full Name");
        table.addHeaderCell("Email");
        table.addHeaderCell("Role");

        List<User> users = userRepository.findAll();
        for (User user : users) {
            table.addCell(String.valueOf(user.getUserID()));
            table.addCell(user.getFullName());
            table.addCell(user.getEmail());
            table.addCell(user.getRole());
        }
        document.add(table);
    }

    private void generatePolicyDetailsReport(Document document) {
        document.add(new Paragraph("Available Policies Report").setBold().setFontSize(16));
        Table table = new Table(UnitValue.createPercentArray(new float[]{1, 3, 2, 5}));
        table.setWidth(UnitValue.createPercentValue(100));
        table.addHeaderCell("ID");
        table.addHeaderCell("Policy Name");
        table.addHeaderCell("Category");
        table.addHeaderCell("Description");

        List<Policy> policies = policyRepository.findAll();
        for (Policy policy : policies) {
            table.addCell(String.valueOf(policy.getPolicyID()));
            table.addCell(policy.getPolicyName());
            table.addCell(policy.getCategory());
            table.addCell(policy.getDescription());
        }
        document.add(table);
    }

    // Add other private methods for other report types here (customer policy, claim, financial)
    // For brevity, I've included the most important one. The others follow the same pattern.
    private void generateCustomerPolicyDetailsReport(Document document) {
        document.add(new Paragraph("Customer Applied Policies Report").setBold().setFontSize(16));
        Table table = new Table(UnitValue.createPercentArray(new float[]{1, 2, 2, 2, 2, 2}));
        table.setWidth(UnitValue.createPercentValue(100));
        table.addHeaderCell("App ID");
        table.addHeaderCell("Customer Name");
        table.addHeaderCell("Policy Name");
        table.addHeaderCell("Coverage");
        table.addHeaderCell("Term");
        table.addHeaderCell("Status");

        List<CustomerPolicy> customerPolicies = customerPolicyRepository.findAll();
        for (CustomerPolicy cp : customerPolicies) {
            table.addCell(String.valueOf(cp.getCustomerPolicyID()));
            table.addCell(cp.getApplicant().getFullName());
            table.addCell(cp.getPolicy().getPolicyName());
            table.addCell("$" + cp.getCoverageAmount().toString());
            table.addCell(cp.getTimePeriodMonths() + " Months");
            table.addCell(cp.getStatus());
        }
        document.add(table);
    }

    private void generateClaimDetailsReport(Document document) {
        document.add(new Paragraph("Customer Claims Report").setBold().setFontSize(16));
        Table table = new Table(UnitValue.createPercentArray(new float[]{1, 2, 2, 2, 2, 2}));
        table.setWidth(UnitValue.createPercentValue(100));
        table.addHeaderCell("Claim ID");
        table.addHeaderCell("Customer Name");
        table.addHeaderCell("Claim Name");
        table.addHeaderCell("Policy Name");
        table.addHeaderCell("Amount");
        table.addHeaderCell("Status");

        List<Claim> claims = claimRepository.findAll();
        for (Claim claim : claims) {
            table.addCell(String.valueOf(claim.getClaimID()));
            table.addCell(claim.getApplicant().getFullName());
            table.addCell(claim.getClaimName());
            table.addCell(claim.getCustomerPolicy().getPolicy().getPolicyName());
            table.addCell("$" + claim.getAmount().toString());
            table.addCell(claim.getStatus());
        }
        document.add(table);
    }

    private void generateFinancialDetailsReport(Document document) {
        document.add(new Paragraph("Financial Transactions Report").setBold().setFontSize(16));
        Table table = new Table(UnitValue.createPercentArray(new float[]{1, 2, 2, 3, 2, 3}));
        table.setWidth(UnitValue.createPercentValue(100));
        table.addHeaderCell("Payment ID");
        table.addHeaderCell("Customer Name");
        table.addHeaderCell("Policy Name");
        table.addHeaderCell("Stripe ID");
        table.addHeaderCell("Amount Paid");
        table.addHeaderCell("Date");

        List<PaymentHistory> payments = paymentHistoryRepository.findAll();
        for (PaymentHistory payment : payments) {
            table.addCell(String.valueOf(payment.getPaymentID()));
            table.addCell(payment.getApplicant().getFullName());
            table.addCell(payment.getCustomerPolicy().getPolicy().getPolicyName());
            table.addCell(payment.getStripeChargeID());
            table.addCell("$" + payment.getAmountPaid().toString());
            table.addCell(payment.getPaymentDate().toLocalDate().toString());
        }
        document.add(table);
    }
}