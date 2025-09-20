package com.medapp.patientservice.repo;

import com.medapp.patientservice.domain.Patient;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PatientRepository extends JpaRepository<Patient, Long> {}
