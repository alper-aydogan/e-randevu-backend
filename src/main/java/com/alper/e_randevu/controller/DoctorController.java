package com.alper.e_randevu.controller;

import com.alper.e_randevu.dto.DoctorRequestDto;
import com.alper.e_randevu.entity.Doctor;
import com.alper.e_randevu.service.DoctorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping(path = "/create")
    public ResponseEntity<Doctor> create(@RequestBody DoctorRequestDto dto) {
        return ResponseEntity.ok(doctorService.saveDoctor(dto));
    }

    @GetMapping(path = "/list")
    public ResponseEntity<List<Doctor>> getAll() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }
}