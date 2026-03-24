package com.alper.e_randevu.service.impl;

import com.alper.e_randevu.dto.DoctorRequestDto;
import com.alper.e_randevu.entity.Doctor;
import com.alper.e_randevu.repository.DoctorRepository;
import com.alper.e_randevu.service.DoctorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorServiceImpl(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    public Doctor saveDoctor(DoctorRequestDto dto) {
        Doctor doctor = new Doctor();
        doctor.setName(dto.getName());
        doctor.setBranch(dto.getBranch());
        return doctorRepository.save(doctor);
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }
}