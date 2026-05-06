package com.insurance.system.healthinsurancesystembackend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class RegisterUserDto {
    private String fullName;
    private String email;
    private String password;
    private String nic;
    private String address;
    private LocalDate dob;
    private String phoneNumber;
}