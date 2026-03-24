package com.alper.e_randevu.service;

import com.alper.e_randevu.dto.AppointmentRequestDto;

import com.alper.e_randevu.entity.Appointment;
import java.util.List;

public interface AppointmentService {

    Appointment saveAppointment(AppointmentRequestDto appointmentRequestDTO);
    List<Appointment> getAllAppointments();
}