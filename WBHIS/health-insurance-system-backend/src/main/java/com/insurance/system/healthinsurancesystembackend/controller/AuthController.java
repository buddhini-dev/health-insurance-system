package com.insurance.system.healthinsurancesystembackend.controller;

import com.insurance.system.healthinsurancesystembackend.dto.LoginRequestDto;
import com.insurance.system.healthinsurancesystembackend.dto.LoginResponseDto;
import com.insurance.system.healthinsurancesystembackend.dto.RegisterUserDto;
import com.insurance.system.healthinsurancesystembackend.entity.User;
import com.insurance.system.healthinsurancesystembackend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal; // Add this import
import org.springframework.security.core.userdetails.UserDetails; // Add this import
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // --- ADD THIS NEW DEBUGGING METHOD ---
    @GetMapping("/me")
    public ResponseEntity<?> getLoggedInUserDetails(@AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails == null) {
            return ResponseEntity.badRequest().body("No user is currently logged in.");
        }
        return ResponseEntity.ok(userDetails);
    }
    // ------------------------------------

    // This is the endpoint for logging in
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto) {
        LoginResponseDto response = authService.loginUser(loginRequestDto);
        return ResponseEntity.ok(response);
    }

    // This is your existing endpoint for registration
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterUserDto registerUserDto) {
        try {
            User registeredUser = authService.registerUser(registerUserDto);
            return ResponseEntity.ok("User registered successfully!");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}