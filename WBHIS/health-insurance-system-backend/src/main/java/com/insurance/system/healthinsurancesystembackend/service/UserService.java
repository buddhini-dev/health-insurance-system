package com.insurance.system.healthinsurancesystembackend.service;

import com.insurance.system.healthinsurancesystembackend.dto.UpdateUserDto; // Add this import
import com.insurance.system.healthinsurancesystembackend.dto.UserDto;
import com.insurance.system.healthinsurancesystembackend.entity.User;
import com.insurance.system.healthinsurancesystembackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map; // Add this import
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // --- NEW METHODS ---

    public User updateUserRole(Integer userId, String newRole) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        user.setRole(newRole);
        return userRepository.save(user);
    }

    public Map<String, Long> getRoleCounts() {
        return userRepository.findAll().stream()
                .collect(Collectors.groupingBy(User::getRole, Collectors.counting()));
    }

    public void deleteUser(Integer userId) {
        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User not found with id: " + userId);
        }
        userRepository.deleteById(userId);
    }

    public User updateUserDetails(Integer userId, UpdateUserDto updateUserDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        user.setFullName(updateUserDto.getFullName());
        user.setEmail(updateUserDto.getEmail());
        user.setNic(updateUserDto.getNic());
        user.setAddress(updateUserDto.getAddress());
        user.setPhoneNumber(updateUserDto.getPhoneNumber());

        return userRepository.save(user);
    }

    // --- EXISTING METHODS ---

    public List<UserDto> findAllUsers() {
        return userRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public List<UserDto> findAllCustomers() {
        return userRepository.findAll().stream()
                .filter(user -> "ROLE_CUSTOMER".equals(user.getRole()))
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private UserDto convertToDto(User user) {
        UserDto dto = new UserDto();
        dto.setUserID(user.getUserID());
        dto.setFullName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setNic(user.getNic());
        dto.setDob(user.getDob());
        dto.setAddress(user.getAddress());
        dto.setPhoneNumber(user.getPhoneNumber());
        return dto;
    }
}