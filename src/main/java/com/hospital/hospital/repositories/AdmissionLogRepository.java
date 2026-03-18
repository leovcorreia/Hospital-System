package com.hospital.hospital.repositories;

import com.hospital.hospital.entities.AdmissionLog;
import com.hospital.hospital.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdmissionLogRepository extends JpaRepository<AdmissionLog, Long> {
}
