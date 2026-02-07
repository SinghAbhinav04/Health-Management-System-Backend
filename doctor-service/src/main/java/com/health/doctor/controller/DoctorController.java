package com.health.doctor.controller;

import com.health.doctor.dto.AvailabilityRequest;
import com.health.doctor.dto.DoctorRequest;
import com.health.doctor.entity.Doctor;
import com.health.doctor.entity.DoctorAvailability;
import com.health.doctor.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorService service;

    @PostMapping
    public ResponseEntity<Doctor> createProfile(@RequestBody DoctorRequest request) {
        return ResponseEntity.ok(service.createDoctorProfile(request));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Doctor> getDoctorByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getDoctorProfile(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getDoctorById(id));
    }

    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return ResponseEntity.ok(service.getAllDoctors());
    }

    @GetMapping("/search")
    public ResponseEntity<List<Doctor>> searchDoctors(@RequestParam String query) {
        return ResponseEntity.ok(service.searchDoctors(query));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Doctor>> filterDoctors(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) Integer minExperience) {
        return ResponseEntity.ok(service.filterDoctors(city, minExperience));
    }

    @PostMapping("/{doctorId}/availability")
    public ResponseEntity<DoctorAvailability> addAvailability(@PathVariable Long doctorId,
            @RequestBody AvailabilityRequest request) {
        return ResponseEntity.ok(service.addAvailability(doctorId, request));
    }

    @GetMapping("/{doctorId}/availability")
    public ResponseEntity<List<DoctorAvailability>> getAvailability(@PathVariable Long doctorId) {
        return ResponseEntity.ok(service.getDoctorAvailability(doctorId));
    }
}
