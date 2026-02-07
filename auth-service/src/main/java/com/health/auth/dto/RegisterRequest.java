package com.health.auth.dto;

import com.health.auth.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {
    private String email;
    private String password;
    private Role role;

    // Common Profile Fields
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String gender; // MALE, FEMALE
    private String city;

    // Patient Specific
    private String dateOfBirth; // YYYY-MM-DD
    private String address;
    private String bloodGroup;

    // Doctor Specific
    private String specialization;
    private String qualification;
    private Integer yearsOfExperience;
    private Double consultationFee;
    private String bio;
}
