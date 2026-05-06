package com.insurance.system.healthinsurancesystembackend.dto;

import lombok.Data;

@Data
public class UpdateUserDto {
    private String fullName;
    private String email;
    private String nic;
    private String address;
    private String phoneNumber;
}