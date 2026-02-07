package com.health.doctor.service;

import com.health.doctor.dto.AvailabilityRequest;
import com.health.doctor.dto.DoctorRequest;
import com.health.doctor.entity.Doctor;
import com.health.doctor.entity.DoctorAvailability;
import com.health.doctor.repository.DoctorAvailabilityRepository;
import com.health.doctor.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DoctorAvailabilityRepository availabilityRepository;

    public Doctor createDoctorProfile(DoctorRequest request) {
        if (doctorRepository.existsByUserId(request.getUserId())) {
            throw new RuntimeException("Doctor profile already exists for user ID: " + request.getUserId());
        }
        Doctor doctor = new Doctor();
        doctor.setUserId(request.getUserId());
        doctor.setFirstName(request.getFirstName());
        doctor.setLastName(request.getLastName());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setQualification(request.getQualification());
        doctor.setYearsOfExperience(request.getYearsOfExperience());
        doctor.setConsultationFee(request.getConsultationFee());
        doctor.setBio(request.getBio());
        doctor.setCity(request.getCity());
        doctor.setIsVerified(false);

        return doctorRepository.save(doctor);
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + id));
    }

    public Doctor getDoctorProfile(Long userId) {
        return doctorRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException(
                        "Doctor profile (UserID: " + userId + ") not found. Please create a profile."));
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public List<Doctor> searchDoctors(String query) {
        return doctorRepository.searchDoctors(query);
    }

    public List<Doctor> filterDoctors(String city, Integer minExp) {
        if (city != null && !city.isEmpty() && minExp != null) {
            return doctorRepository.findByCityContainingIgnoreCaseAndYearsOfExperienceGreaterThanEqual(city, minExp);
        } else if (city != null && !city.isEmpty()) {
            return doctorRepository.findByCityContainingIgnoreCase(city);
        } else if (minExp != null) {
            return doctorRepository.findByYearsOfExperienceGreaterThanEqual(minExp);
        } else {
            return getAllDoctors();
        }
    }

    public DoctorAvailability addAvailability(Long doctorId, AvailabilityRequest request) {
        DoctorAvailability availability = new DoctorAvailability();
        availability.setDoctorId(doctorId);
        availability.setDayOfWeek(request.getDayOfWeek());
        availability.setStartTime(request.getStartTime());
        availability.setEndTime(request.getEndTime());
        availability.setIsAvailable(true);

        return availabilityRepository.save(availability);
    }

    public List<DoctorAvailability> getDoctorAvailability(Long doctorId) {
        return availabilityRepository.findByDoctorId(doctorId);
    }
}
