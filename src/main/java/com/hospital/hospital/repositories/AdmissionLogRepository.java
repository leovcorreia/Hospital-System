package com.hospital.hospital.repositories;

import com.hospital.hospital.entities.AdmissionLog;
import com.hospital.hospital.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface AdmissionLogRepository extends JpaRepository<AdmissionLog, Long> {

    @Query(nativeQuery = true, value = """
        SELECT EXISTS (
            SELECT 1
            FROM admission_log a
            WHERE a.patient_id = :patientId
            AND a.admission_status = 'ADMISSION'
            AND NOT EXISTS (
                SELECT 1
                FROM admission_log d
                WHERE d.patient_id = a.patient_id
                AND d.admission_status = 'DISCHARGE'
                AND d.admission_date > a.admission_date
            )
        )
    """)
    boolean isPatientCurrentlyAdmitted(Long patientId);

}
