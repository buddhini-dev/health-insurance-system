package com.insurance.system.healthinsurancesystembackend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class UserDto {
    private int userID;
    private String fullName;
    private String email;
    private String role;
    // Fields for User Manager View
    private String nic;
    private LocalDate dob;
    private String address;
    private String phoneNumber;
}