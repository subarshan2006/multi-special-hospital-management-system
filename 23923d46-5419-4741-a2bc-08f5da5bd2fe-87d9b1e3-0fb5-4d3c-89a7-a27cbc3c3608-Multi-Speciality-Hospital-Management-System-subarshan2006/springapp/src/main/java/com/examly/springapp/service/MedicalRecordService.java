package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.model.MedicalRecord;

public interface MedicalRecordService {

    MedicalRecord createMedicalRecord(MedicalRecord medicalRecord);

    List<MedicalRecord> getAllMedicalRecords();

    List<MedicalRecord> getMedicalRecordsByPatient(Long patientId);

    Optional<MedicalRecord> getMedicalRecordById(Long id);

    MedicalRecord updateMedicalRecord(Long id, MedicalRecord medicalRecord);

    boolean deleteMedicalRecord(Long id);
}
