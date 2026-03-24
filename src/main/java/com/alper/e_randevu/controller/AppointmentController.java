package com.alper.e_randevu.controller;

import com.alper.e_randevu.dto.AppointmentRequestDto;
import com.alper.e_randevu.entity.Appointment;
import com.alper.e_randevu.service.AppointmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping(path = "/create")
    public ResponseEntity<Appointment> create(@RequestBody AppointmentRequestDto dto) {
        return ResponseEntity.ok(appointmentService.saveAppointment(dto));
    }

    @GetMapping(path = "/list")
    public ResponseEntity<List<Appointment>> getAll() {
        return ResponseEntity.ok(appointmentService.getAllAppointments());
    }
}