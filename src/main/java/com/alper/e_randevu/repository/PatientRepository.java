package com.alper.e_randevu.repository;

import com.alper.e_randevu.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository  extends JpaRepository<Patient, Long> {

}
