package com.alper.e_randevu.service;

import com.alper.e_randevu.dto.DoctorRequestDto;
import com.alper.e_randevu.entity.Doctor;
import java.util.List;

public interface DoctorService {
    Doctor saveDoctor(DoctorRequestDto doctorRequestDto);
    List<Doctor> getAllDoctors();
}