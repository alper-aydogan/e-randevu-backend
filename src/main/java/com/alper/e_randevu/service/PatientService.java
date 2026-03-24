package com.alper.e_randevu.service;

import com.alper.e_randevu.dto.PatientRequestDto;
import com.alper.e_randevu.entity.Patient;
import java.util.List;

public interface PatientService {
    Patient savePatient(PatientRequestDto dto);
    List<Patient> getAllPatients();
}