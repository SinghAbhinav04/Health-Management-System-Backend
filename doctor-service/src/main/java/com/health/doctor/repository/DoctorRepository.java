package com.health.doctor.repository;

import com.health.doctor.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
        Optional<Doctor> findByUserId(Long userId);

        boolean existsByUserId(Long userId);

        // Search functionality
        @Query("SELECT d FROM Doctor d WHERE " +
                        "LOWER(d.firstName) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
                        "LOWER(d.lastName) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
                        "LOWER(d.specialization) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
                        "LOWER(d.city) LIKE LOWER(CONCAT('%', :query, '%'))")
        List<Doctor> searchDoctors(String query);

        // Filter functionality
        List<Doctor> findByCityContainingIgnoreCaseAndYearsOfExperienceGreaterThanEqual(String city,
                        Integer yearsOfExperience);

        List<Doctor> findByCityContainingIgnoreCase(String city);

        List<Doctor> findByYearsOfExperienceGreaterThanEqual(Integer yearsOfExperience);

        // Default City Migration
        @org.springframework.data.jpa.repository.Modifying
        @org.springframework.data.jpa.repository.Query("UPDATE Doctor d SET d.city = 'Delhi' WHERE d.city IS NULL")
        void updateNullCitiesToDefault();
}
