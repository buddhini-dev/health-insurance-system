package com.insurance.system.healthinsurancesystembackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDto {
    private String token; // Changed from 'email'
    private String fullName;
    private String role;
}