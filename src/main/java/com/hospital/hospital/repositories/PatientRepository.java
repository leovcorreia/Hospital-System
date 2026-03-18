package com.hospital.hospital.repositories;

import com.hospital.hospital.entities.Patient;
import com.hospital.hospital.entities.Ward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
}
