package com.health.appointment.service;

import com.health.appointment.dto.AppointmentRequest;
import com.health.appointment.entity.Appointment;
import com.health.appointment.entity.AppointmentStatus;
import com.health.appointment.entity.PaymentStatus;
import com.health.appointment.repository.AppointmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repository;

    @Transactional
    public Appointment bookAppointment(AppointmentRequest request) {
        // Concurrency Check: Check if slot is taken
        boolean isSlotTaken = repository.existsByDoctorIdAndDateAndTimeOverlap(
                request.getDoctorId(),
                request.getAppointmentDate(),
                request.getStartTime(),
                request.getEndTime());

        if (isSlotTaken) {
            throw new RuntimeException("Doctor is not available at this time (Double Booking Prevented)");
        }

        Appointment appointment = Appointment.builder()
                .patientId(request.getPatientId())
                .doctorId(request.getDoctorId())
                .appointmentDate(request.getAppointmentDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .status(AppointmentStatus.PENDING)
                .reason(request.getReason())
                .feeAmount(request.getFeeAmount())
                .paymentStatus(PaymentStatus.PENDING)
                .build();

        return repository.save(appointment);
    }

    public Appointment getAppointmentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + id));
    }

    public List<Appointment> getAppointmentsByPatient(Long patientId) {
        return repository.findByPatientId(patientId);
    }

    public List<Appointment> getAppointmentsByDoctor(Long doctorId) {
        return repository.findByDoctorId(doctorId);
    }

    public Appointment cancelAppointment(Long id) {
        Appointment appointment = getAppointmentById(id);
        appointment.setStatus(AppointmentStatus.CANCELLED);
        return repository.save(appointment);
    }

    public Appointment approveAppointment(Long id) {
        Appointment appointment = getAppointmentById(id);
        if (appointment.getStatus() != AppointmentStatus.PENDING) {
            throw new RuntimeException("Only pending appointments can be approved.");
        }
        appointment.setStatus(AppointmentStatus.BOOKED);
        return repository.save(appointment);
    }

    public Appointment rejectAppointment(Long id, String reason) {
        Appointment appointment = getAppointmentById(id);
        if (appointment.getStatus() != AppointmentStatus.PENDING) {
            throw new RuntimeException("Only pending appointments can be rejected.");
        }
        appointment.setStatus(AppointmentStatus.REJECTED);
        appointment.setRejectionReason(reason);
        return repository.save(appointment);
    }

    public long getUniquePatientCountForDoctor(Long doctorId) {
        return repository.findDistinctPatientCountByDoctorId(doctorId);
    }
}
