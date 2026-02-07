package com.health.auth.service;

import com.health.auth.dto.AuthRequest;
import com.health.auth.dto.RegisterRequest;
import com.health.auth.entity.Role;
import com.health.auth.entity.User;
import com.health.auth.repository.UserRepository;
import com.health.auth.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AuthService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private RestTemplate restTemplate;

    public String saveUser(RegisterRequest request) {
        if (repository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("User already exists");
        }
        User user = User.builder()
                .email(request.getEmail())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .isActive(true)
                .build();
        User savedUser = repository.save(user);

        // Create Profile in respective service
        if (request.getRole() == Role.PATIENT) {
            createPatientProfile(savedUser.getId(), request);
        } else if (request.getRole() == Role.DOCTOR) {
            createDoctorProfile(savedUser.getId(), request);
        }

        return "User registration successful";
    }

    private void createPatientProfile(Long userId, RegisterRequest request) {
        String url = "http://localhost:8082/patients";
        // Construct Patient Request Payload manually as Map to avoid dependency mess
        java.util.Map<String, Object> patientData = new java.util.HashMap<>();
        patientData.put("userId", userId);
        patientData.put("firstName", request.getFirstName());
        patientData.put("lastName", request.getLastName());
        patientData.put("dateOfBirth", request.getDateOfBirth());
        patientData.put("gender", request.getGender());
        patientData.put("phoneNumber", request.getPhoneNumber());
        patientData.put("address", request.getAddress());
        patientData.put("city", request.getCity());
        patientData.put("bloodGroup", request.getBloodGroup());

        restTemplate.postForEntity(url, patientData, String.class);
    }

    private void createDoctorProfile(Long userId, RegisterRequest request) {
        String url = "http://localhost:8083/doctors";
        java.util.Map<String, Object> doctorData = new java.util.HashMap<>();
        doctorData.put("userId", userId);
        doctorData.put("firstName", request.getFirstName());
        doctorData.put("lastName", request.getLastName());
        doctorData.put("specialization", request.getSpecialization());
        doctorData.put("qualification", request.getQualification());
        doctorData.put("yearsOfExperience", request.getYearsOfExperience());
        doctorData.put("consultationFee", request.getConsultationFee());
        doctorData.put("city", request.getCity());
        doctorData.put("bio", request.getBio());

        restTemplate.postForEntity(url, doctorData, String.class);
    }

    public String generateToken(String username, Role expectedRole) {
        User user = repository.findByEmail(username).orElseThrow(() -> new RuntimeException("User not found"));
        if (expectedRole != null && !user.getRole().equals(expectedRole)) {
            throw new RuntimeException("Invalid role selected. You are registered as " + user.getRole());
        }
        return jwtUtil.generateToken(username, user.getId(), user.getRole().name());
    }

    public void validateToken(String token) {
        jwtUtil.validateToken(token);
    }
}
