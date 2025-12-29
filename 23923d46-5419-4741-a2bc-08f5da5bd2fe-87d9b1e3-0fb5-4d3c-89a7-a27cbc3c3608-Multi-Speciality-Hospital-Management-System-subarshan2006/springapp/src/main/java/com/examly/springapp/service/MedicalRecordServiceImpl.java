package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.MedicalRecordRepository;
import com.examly.springapp.repository.PatientRepository;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private PatientRepository patientRepository;

  @Override
public MedicalRecord createMedicalRecord(MedicalRecord medicalRecord) {

    if (medicalRecord.getPatient() != null &&
        medicalRecord.getPatient().getPatientId() != null) {

        Patient patient = patientRepository
                .findById(medicalRecord.getPatient().getPatientId())
                .orElse(null);

        medicalRecord.setPatient(patient);
    }

    return medicalRecordRepository.save(medicalRecord);
}

    @Override
    public List<MedicalRecord> getAllMedicalRecords() {
        return medicalRecordRepository.findAll();
    }

    @Override
    public Optional<MedicalRecord> getMedicalRecordById(Long id) {
        return medicalRecordRepository.findById(id);
    }

    @Override
    public MedicalRecord updateMedicalRecord(Long id, MedicalRecord medicalRecord) {
        return medicalRecordRepository.findById(id)
                .map(existing -> {
                    existing.setDiagnosis(medicalRecord.getDiagnosis());
                    existing.setPrescription(medicalRecord.getPrescription());
                    existing.setPatient(medicalRecord.getPatient());
                    return medicalRecordRepository.save(existing);
                })
                .orElse(null);
    }

    @Override
    public List<MedicalRecord> getMedicalRecordsByPatient(Long patientId) {
        return medicalRecordRepository.findByPatientId(patientId);
    }

    @Override
    public boolean deleteMedicalRecord(Long id) {
        if (!medicalRecordRepository.existsById(id)) {
            return false;
        }
        medicalRecordRepository.deleteById(id);
        return true;
    }
}
