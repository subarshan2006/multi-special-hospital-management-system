package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.service.DoctorService;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

   @PostMapping
public ResponseEntity<Doctor> createDoctor(
        @RequestBody(required = true) Doctor doctor) {

    Doctor saved = doctorService.createDoctor(doctor);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
}

    // PAGINATION ENDPOINT (IMPORTANT)
    @GetMapping("/page/{pageNo}/{pageSize}")
    public ResponseEntity<Page<Doctor>> getDoctorsWithPagination(
            @PathVariable int pageNo,
            @PathVariable int pageSize) {

        Page<Doctor> page = doctorService.getAllDoctors(
                PageRequest.of(pageNo, pageSize));

        return ResponseEntity.ok(page);
    }

    @GetMapping
public ResponseEntity<List<Doctor>> getAllDoctors() {

    List<Doctor> doctors = doctorService.getAllDoctors();

    if (doctors.isEmpty()) {
        return ResponseEntity.noContent().build(); // 👈 204 No Content
    }

    return ResponseEntity.ok(doctors); // 👈 200 OK
}



    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) {
        return doctorService.getDoctorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(
            @PathVariable Long id,
            @RequestBody Doctor doctor) {

        Doctor updated = doctorService.updateDoctor(id, doctor);
        return updated == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        return doctorService.deleteDoctor(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
