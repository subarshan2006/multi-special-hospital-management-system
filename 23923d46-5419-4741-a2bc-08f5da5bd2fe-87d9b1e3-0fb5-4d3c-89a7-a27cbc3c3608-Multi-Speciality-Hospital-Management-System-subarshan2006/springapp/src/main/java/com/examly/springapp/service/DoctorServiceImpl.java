package com.examly.springapp.service;

import java.util.Optional;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.repository.DoctorRepository;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public Doctor createDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

      @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    
    @Override
    public Page<Doctor> getAllDoctors(Pageable pageable) {
        return doctorRepository.findAll(pageable);
    }

    @Override
    public Optional<Doctor> getDoctorById(Long id) {
        return doctorRepository.findById(id);
    }

    @Override
    public Doctor updateDoctor(Long id, Doctor doctor) {
        return doctorRepository.findById(id).map(existing -> {
            existing.setName(doctor.getName());
            existing.setEmail(doctor.getEmail());
            existing.setPhone(doctor.getPhone());
            existing.setSpecialization(doctor.getSpecialization());
            existing.setRoomNumber(doctor.getRoomNumber());
            return doctorRepository.save(existing);
        }).orElse(null);
    }

    @Override
    public boolean deleteDoctor(Long id) {
        if (!doctorRepository.existsById(id)) {
            return false;
        }
        doctorRepository.deleteById(id);
        return true;
    }
}
