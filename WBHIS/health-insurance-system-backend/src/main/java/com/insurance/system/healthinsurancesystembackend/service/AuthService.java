package com.insurance.system.healthinsurancesystembackend.service;

import com.insurance.system.healthinsurancesystembackend.dto.LoginRequestDto;
import com.insurance.system.healthinsurancesystembackend.dto.LoginResponseDto;
import com.insurance.system.healthinsurancesystembackend.dto.RegisterUserDto;
import com.insurance.system.healthinsurancesystembackend.entity.User;
import com.insurance.system.healthinsurancesystembackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsService userDetailsService; // New Injection

    @Autowired
    private JwtUtil jwtUtil; // New Injection

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // This method is now updated to generate and return a JWT
    public LoginResponseDto loginUser(LoginRequestDto loginRequestDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getEmail(), loginRequestDto.getPassword())
        );

        final UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequestDto.getEmail());
        final String jwt = jwtUtil.generateToken(userDetails);

        User user = userRepository.findByEmail(loginRequestDto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found after authentication"));

        // We now return the JWT token along with the user info
        return new LoginResponseDto(jwt, user.getFullName(), user.getRole());
    }

    // This registration method remains the same
    public User registerUser(RegisterUserDto dto) {
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Error: Email is already in use!");
        }
        if (userRepository.findByNic(dto.getNic()).isPresent()) {
            throw new RuntimeException("Error: NIC is already registered!");
        }

        User newUser = new User();
        newUser.setFullName(dto.getFullName());
        newUser.setEmail(dto.getEmail());
        newUser.setNic(dto.getNic());
        newUser.setDob(dto.getDob());
        newUser.setAddress(dto.getAddress());
        newUser.setPhoneNumber(dto.getPhoneNumber());
        newUser.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        newUser.setRole("ROLE_CUSTOMER");
        newUser.setCreatedAt(LocalDateTime.now());

        return userRepository.save(newUser);
    }
}