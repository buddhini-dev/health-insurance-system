package com.insurance.system.healthinsurancesystembackend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "UserID") // Explicitly maps to the UserID column
    private int userID;

    @Column(name = "FullName") // Explicitly maps to the FullName column
    private String fullName;

    @Column(name = "NIC", unique = true) // Explicitly maps to the NIC column
    private String nic;

    @Column(name = "DOB") // Explicitly maps to the DOB column
    private LocalDate dob;

    @Column(name = "Email", unique = true) // Explicitly maps to the Email column
    private String email;

    @Column(name = "PasswordHash") // Explicitly maps to the PasswordHash column
    private String passwordHash;

    @Column(name = "Role") // Explicitly maps to the Role column
    private String role;

    @Column(name = "Address") // Explicitly maps to the Address column
    private String address;

    @Column(name = "PhoneNumber") // Explicitly maps to the PhoneNumber column
    private String phoneNumber;

    @Column(name = "CreatedAt") // Explicitly maps to the CreatedAt column
    private LocalDateTime createdAt;
}