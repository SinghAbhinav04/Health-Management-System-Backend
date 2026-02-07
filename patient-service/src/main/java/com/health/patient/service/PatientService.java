package com.health.patient.service;

import com.health.patient.dto.PatientRequest;
import com.health.patient.entity.Patient;
import com.health.patient.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository repository;

    public Patient createPatient(PatientRequest request) {
        if (repository.existsByUserId(request.getUserId())) {
            throw new RuntimeException("Patient profile already exists for user ID: " + request.getUserId());
        }
        Patient patient = new Patient();
        patient.setUserId(request.getUserId());
        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setGender(request.getGender());
        patient.setPhoneNumber(request.getPhoneNumber());
        patient.setAddress(request.getAddress());
        patient.setCity(request.getCity());
        patient.setBloodGroup(request.getBloodGroup());

        return repository.save(patient);
    }

    public Patient getPatientById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with ID: " + id));
    }

    public Patient getPatientByUserId(Long userId) {
        return repository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Patient not found for User ID: " + userId));
    }

    public Patient updatePatient(Long id, PatientRequest request) {
        Patient existingPatient = getPatientById(id);

        existingPatient.setFirstName(request.getFirstName());
        existingPatient.setLastName(request.getLastName());
        existingPatient.setDateOfBirth(request.getDateOfBirth());
        existingPatient.setGender(request.getGender());
        existingPatient.setPhoneNumber(request.getPhoneNumber());
        existingPatient.setAddress(request.getAddress());
        existingPatient.setCity(request.getCity());
        existingPatient.setBloodGroup(request.getBloodGroup());

        return repository.save(existingPatient);
    }

    public List<Patient> getAllPatients() {
        return repository.findAll();
    }
}
