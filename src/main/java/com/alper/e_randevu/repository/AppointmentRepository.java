package com.alper.e_randevu.repository;

import com.alper.e_randevu.entity.Appointment;
import com.alper.e_randevu.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    // Hem tarihi hem saati kontrol eder
    boolean existsByDoctorAndDateAndTime(Doctor doctor, LocalDate date, LocalTime time);
}