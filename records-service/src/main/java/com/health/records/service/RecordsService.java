package com.health.records.service;

import com.health.records.entity.MedicalRecord;
import com.health.records.entity.RecordType;
import com.health.records.repository.MedicalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
public class RecordsService {

    @Autowired
    private MedicalRecordRepository repository;

    private final String UPLOAD_DIR = "uploads/";

    public MedicalRecord uploadRecord(Long patientId, Long doctorId, Long appointmentId,
            RecordType recordType, String title, String description,
            MultipartFile file) throws IOException {

        // Ensure upload directory exists
        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Save file locally (Simulating S3)
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        MedicalRecord record = MedicalRecord.builder()
                .patientId(patientId)
                .doctorId(doctorId)
                .appointmentId(appointmentId)
                .recordType(recordType)
                .title(title)
                .description(description)
                .fileUrl(filePath.toString())
                .build();

        return repository.save(record);
    }

    public List<MedicalRecord> getPatientRecords(Long patientId) {
        return repository.findByPatientId(patientId);
    }
}
