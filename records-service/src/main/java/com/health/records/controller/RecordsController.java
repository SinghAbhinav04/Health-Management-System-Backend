package com.health.records.controller;

import com.health.records.entity.MedicalRecord;
import com.health.records.entity.RecordType;
import com.health.records.service.RecordsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/records")
public class RecordsController {

    @Autowired
    private RecordsService service;

    @PostMapping("/upload")
    public ResponseEntity<MedicalRecord> uploadRecord(
            @RequestParam("patientId") Long patientId,
            @RequestParam(value = "doctorId", required = false) Long doctorId,
            @RequestParam(value = "appointmentId", required = false) Long appointmentId,
            @RequestParam("recordType") RecordType recordType,
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("file") MultipartFile file) {
        try {
            return ResponseEntity
                    .ok(service.uploadRecord(patientId, doctorId, appointmentId, recordType, title, description, file));
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file", e);
        }
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<MedicalRecord>> getPatientRecords(@PathVariable Long patientId) {
        return ResponseEntity.ok(service.getPatientRecords(patientId));
    }
}
