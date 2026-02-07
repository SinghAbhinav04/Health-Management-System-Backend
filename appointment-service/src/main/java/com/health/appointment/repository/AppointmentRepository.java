package com.health.appointment.repository;

import com.health.appointment.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
        List<Appointment> findByPatientId(Long patientId);

        List<Appointment> findByDoctorId(Long doctorId);

        List<Appointment> findByDoctorIdAndAppointmentDate(Long doctorId, LocalDate appointmentDate);

        // Check for overlapping appointments
        // Returns true if any appointment exists for the doctor on the same date where
        // time overlaps
        // (StartA < EndB) and (EndA > StartB)
        @Query("SELECT COUNT(a) > 0 FROM Appointment a WHERE " +
                        "a.doctorId = :doctorId AND " +
                        "a.appointmentDate = :date AND " +
                        "a.status != 'CANCELLED' AND " +
                        "((:startTime < a.endTime) AND (:endTime > a.startTime))")
        boolean existsByDoctorIdAndDateAndTimeOverlap(Long doctorId, LocalDate date, LocalTime startTime,
                        LocalTime endTime);

        @Query("SELECT COUNT(DISTINCT a.patientId) FROM Appointment a WHERE a.doctorId = :doctorId AND a.status NOT IN ('CANCELLED', 'REJECTED')")
        long findDistinctPatientCountByDoctorId(Long doctorId);
}
