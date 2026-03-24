package com.alper.e_randevu.controller;

// Kendi yazdığın sınıfların importları
import com.alper.e_randevu.dto.PatientRequestDto;
import com.alper.e_randevu.entity.Patient;
import com.alper.e_randevu.service.PatientService;

// Spring Framework ve Java standart kütüphaneleri
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping(path = "/create")
    public ResponseEntity<Patient> create(@RequestBody PatientRequestDto dto) {
        return ResponseEntity.ok(patientService.savePatient(dto));
    }

    @GetMapping("/list")
    public ResponseEntity<List<Patient>> getAll() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }
}