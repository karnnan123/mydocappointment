package com.bookmyservice.controller;

import com.bookmyservice.entity.Doctor;
import com.bookmyservice.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = "*")
public class DoctorController {
    
    @Autowired
    private DoctorRepository doctorRepository;
    
    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return ResponseEntity.ok(doctorRepository.findAll());
    }
    
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<List<Doctor>> getDoctorsBySpecialization(@PathVariable String specialization) {
        return ResponseEntity.ok(doctorRepository.findBySpecialization(specialization));
    }
    
    @GetMapping("/district/{district}")
    public ResponseEntity<List<Doctor>> getDoctorsByDistrict(@PathVariable String district) {
        return ResponseEntity.ok(doctorRepository.findByDistrict(district));
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Doctor>> searchDoctors(
            @RequestParam(required = false) String specialization,
            @RequestParam(required = false) String district) {
        
        if (specialization != null && district != null) {
            return ResponseEntity.ok(doctorRepository.findBySpecializationAndDistrict(specialization, district));
        } else if (specialization != null) {
            return ResponseEntity.ok(doctorRepository.findBySpecialization(specialization));
        } else if (district != null) {
            return ResponseEntity.ok(doctorRepository.findByDistrict(district));
        } else {
            return ResponseEntity.ok(doctorRepository.findAll());
        }
    }
}