package com.alper.e_randevu.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentRequestDto {
    private LocalDate date;
    private LocalTime time;
    private Long doctorId;
    private Long patientId;

    // Getter ve Setter metodları (Kırmızıları söndüren asıl kısım)
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
}