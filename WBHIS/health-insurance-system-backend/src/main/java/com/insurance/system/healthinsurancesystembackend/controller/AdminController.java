package com.insurance.system.healthinsurancesystembackend.controller;

import com.insurance.system.healthinsurancesystembackend.dto.UpdateUserDto;
import com.insurance.system.healthinsurancesystembackend.dto.UserDto;
import com.insurance.system.healthinsurancesystembackend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    // --- NEW ENDPOINTS ---

    @PutMapping("/users/{userId}/role")
    public ResponseEntity<?> updateUserRole(@PathVariable Integer userId, @RequestBody Map<String, String> roleUpdate) {
        userService.updateUserRole(userId, roleUpdate.get("role"));
        return ResponseEntity.ok("User role updated successfully.");
    }

    @GetMapping("/reporting/role-counts")
    public ResponseEntity<Map<String, Long>> getRoleCounts() {
        return ResponseEntity.ok(userService.getRoleCounts());
    }

    @DeleteMapping("/users/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer userId) {
        userService.deleteUser(userId);
        return ResponseEntity.ok("User deleted successfully.");
    }

    @PutMapping("/users/{userId}")
    public ResponseEntity<?> updateUserDetails(@PathVariable Integer userId, @RequestBody UpdateUserDto updateUserDto) {
        userService.updateUserDetails(userId, updateUserDto);
        return ResponseEntity.ok("User details updated successfully.");
    }

    // --- EXISTING ENDPOINT ---

    @GetMapping("/users")
    public ResponseEntity<List<UserDto>> getAllUsers() {
        return ResponseEntity.ok(userService.findAllUsers());
    }
}