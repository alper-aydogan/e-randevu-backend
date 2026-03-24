package com.alper.e_randevu.repository;

import com.alper.e_randevu.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository  extends JpaRepository<Doctor, Long> {

}

