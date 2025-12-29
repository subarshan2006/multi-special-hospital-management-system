package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.model.Doctor;
import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.AppointmentRepository;
import com.examly.springapp.repository.DoctorRepository;
import com.examly.springapp.repository.PatientRepository;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;
   
    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

  @Override
public Appointment createAppointment(Appointment appointment) {

    if (appointment.getPatient() != null &&
        appointment.getPatient().getPatientId() != null) {

        Patient patient = patientRepository
                .findById(appointment.getPatient().getPatientId())
                .orElse(null);

        appointment.setPatient(patient);
    }

    if (appointment.getDoctor() != null &&
        appointment.getDoctor().getDoctorId() != null) {

        Doctor doctor = doctorRepository
                .findById(appointment.getDoctor().getDoctorId())
                .orElse(null);

        appointment.setDoctor(doctor);
    }

    return appointmentRepository.save(appointment);
}

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @Override
    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id).orElse(null);
    }

    @Override
    public List<Appointment> getAppointmentsByStatus(String status) {
    return appointmentRepository.findByStatus(status);
}


    @Override
    public Appointment updateAppointment(Long id, Appointment appointment) {
        Appointment existing = appointmentRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setAppointmentTime(appointment.getAppointmentTime());
        existing.setStatus(appointment.getStatus());
        existing.setNotes(appointment.getNotes());
        existing.setDoctor(appointment.getDoctor());
        existing.setPatient(appointment.getPatient());

        return appointmentRepository.save(existing);
    }

    @Override
    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }
}
