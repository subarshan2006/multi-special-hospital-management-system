package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.service.AppointmentService;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

        public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }
    @PostMapping
public ResponseEntity<Appointment> createAppointment(@RequestBody Appointment appointment) {
    Appointment saved = appointmentService.createAppointment(appointment);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
}



    @GetMapping
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        return ResponseEntity.ok(appointmentService.getAllAppointments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id) {
        Appointment appointment = appointmentService.getAppointmentById(id);
        if (appointment == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(appointment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(
            @PathVariable Long id,
            @RequestBody Appointment appointment) {

        Appointment updated = appointmentService.updateAppointment(id, appointment);
        if (updated == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/status/{status}")
public ResponseEntity<List<Appointment>> getAppointmentsByStatus(@PathVariable String status) {

    List<Appointment> appointments =
            appointmentService.getAppointmentsByStatus(status);

    if (appointments.isEmpty()) {
        return ResponseEntity.noContent().build(); // ✅ 204
    }

    return ResponseEntity.ok(appointments);
}



    @DeleteMapping("/{id}")
public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
    appointmentService.deleteAppointment(id);
    return ResponseEntity.noContent().build(); // 204
}

}
