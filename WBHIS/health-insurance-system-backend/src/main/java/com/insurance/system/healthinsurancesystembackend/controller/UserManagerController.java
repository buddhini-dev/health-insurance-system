package com.insurance.system.healthinsurancesystembackend.controller;

import com.insurance.system.healthinsurancesystembackend.dto.UpdateUserDto;
import com.insurance.system.healthinsurancesystembackend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user-manager")
public class UserManagerController {

    @Autowired
    private UserService userService;

    // This reuses the existing logic from UserService
    @DeleteMapping("/customers/{userId}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Integer userId) {
        userService.deleteUser(userId);
        return ResponseEntity.ok("Customer deleted successfully.");
    }

    // This also reuses the existing logic from UserService
    @PutMapping("/customers/{userId}")
    public ResponseEntity<?> updateCustomerDetails(@PathVariable Integer userId, @RequestBody UpdateUserDto updateUserDto) {
        userService.updateUserDetails(userId, updateUserDto);
        return ResponseEntity.ok("Customer details updated successfully.");
    }
}