package com.hospital.hospital.repositories;

import com.hospital.hospital.entities.Patient;
import com.hospital.hospital.entities.Ward;
import com.hospital.hospital.projections.PatientRoomProjection;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    @Query(nativeQuery = true, value = "SELECT r.id AS roomId, r.room_code AS roomCode, w.specialty AS specialty, h.name AS hospitalName " +
            "FROM patients p " +
            "INNER JOIN admission_log a ON p.id = a.patient_id " +
            "INNER JOIN beds b ON a.bed_id = b.id " +
            "INNER JOIN rooms r ON b.room_id = r.id " +
            "INNER JOIN wards w ON r.ward_id = w.id " +
            "INNER JOIN hospitals h ON w.hospital_id = h.id " +
            "WHERE p.id = :patientId " +
            "AND a.admission_status = 'ADMISSION' ")
    Optional<PatientRoomProjection> patientRoom(Long patientId, Pageable pageable);

}
