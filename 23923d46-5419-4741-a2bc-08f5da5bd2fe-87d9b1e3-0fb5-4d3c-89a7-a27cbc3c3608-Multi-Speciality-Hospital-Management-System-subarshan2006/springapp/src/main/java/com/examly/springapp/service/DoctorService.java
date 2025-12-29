package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import com.examly.springapp.model.Doctor;

public interface DoctorService {

    Doctor createDoctor(Doctor doctor);

    Page<Doctor> getAllDoctors(Pageable pageable);

    List<Doctor> getAllDoctors(); 

    Optional<Doctor> getDoctorById(Long id);

    Doctor updateDoctor(Long id, Doctor doctor);

    boolean deleteDoctor(Long id);

}
