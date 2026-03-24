package com.alper.e_randevu.service.impl;
import com.alper.e_randevu.exception.ResourceNotFoundException;
import com.alper.e_randevu.dto.AppointmentRequestDto;
import com.alper.e_randevu.entity.Appointment;
import com.alper.e_randevu.entity.Doctor;
import com.alper.e_randevu.entity.Patient;
import com.alper.e_randevu.exception.ResourceNotFoundException;
import com.alper.e_randevu.repository.AppointmentRepository;
import com.alper.e_randevu.repository.DoctorRepository;
import com.alper.e_randevu.repository.PatientRepository;
import com.alper.e_randevu.service.AppointmentService;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
                                  DoctorRepository doctorRepository,
                                  PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    @Override
    public Appointment saveAppointment(AppointmentRequestDto dto) {
        // 1. Temel Kontroller
        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doktor bulunamadı!"));
        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Hasta bulunamadı! ID: " + dto.getPatientId()));

        // 2. Geçmiş Tarih Kontrolü
        if (dto.getDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Geçmiş bir tarihe randevu alamazsınız!");
        }

        // 3. Hafta Sonu Kontrolü
        DayOfWeek day = dto.getDate().getDayOfWeek();
        if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
            throw new IllegalArgumentException("Hafta sonu randevu verilememektedir.");
        }

        // 4. Mesai Saati Kontrolü (09:00 - 17:00)
        LocalTime startShift = LocalTime.of(9, 0);
        LocalTime endShift = LocalTime.of(17, 0);
        if (dto.getTime().isBefore(startShift) || dto.getTime().isAfter(endShift)) {
            throw new IllegalArgumentException("Randevu saatleri 09:00 ile 17:00 arasında olmalıdır.");
        }

        // 5. Çakışma Kontrolü
        boolean exists = appointmentRepository.existsByDoctorAndDateAndTime(doctor, dto.getDate(), dto.getTime());
        if (exists) {
            throw new IllegalArgumentException("Bu doktorun bu saatte randevusu zaten dolu!");
        }

        // 6. Kayıt
        Appointment appointment = new Appointment();
        appointment.setDate(dto.getDate());
        appointment.setTime(dto.getTime());
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        return appointmentRepository.save(appointment);
    }



    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }
}