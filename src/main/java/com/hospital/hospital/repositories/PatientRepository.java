package com.hospital.hospital.repositories;

import com.hospital.hospital.entities.Patient;
import com.hospital.hospital.projections.PatientHistoryProjection;
import com.hospital.hospital.projections.PatientIdProjection;
import com.hospital.hospital.projections.PatientRoomProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    @Query(nativeQuery = true, value = "SELECT r.id AS roomId, r.room_code AS roomCode, w.specialty AS specialty, h.name AS hospitalName, b.bed_number AS bedNumber " +
            "FROM patients p " +
            "INNER JOIN admission_log a ON p.id = a.patient_id " +
            "INNER JOIN beds b ON a.bed_id = b.id " +
            "INNER JOIN rooms r ON b.room_id = r.id " +
            "INNER JOIN wards w ON r.ward_id = w.id " +
            "INNER JOIN hospitals h ON w.hospital_id = h.id " +
            "WHERE p.id = :patientId " +
            "AND a.admission_status = 'ADMISSION' ")
    Optional<PatientRoomProjection> patientRoom(Long patientId);

    @Query(nativeQuery = true, value = "SELECT h.name AS hospitalName, w.specialty AS specialty, r.room_code AS roomCode, p.name AS patientName, a.admission_date AS admissionDate " +
            "            FROM patients p " +
            "            INNER JOIN admission_log a ON p.id = a.patient_id " +
            "            INNER JOIN beds b ON a.bed_id = b.id " +
            "            INNER JOIN rooms r ON b.room_id = r.id " +
            "            INNER JOIN wards w ON r.ward_id = w.id " +
            "            INNER JOIN hospitals h ON w.hospital_id = h.id " +
            "            WHERE p.id = :patientId " +
            "            AND a.admission_status = 'ADMISSION' ")
    PatientIdProjection patientId(Long patientId);

    @Query(nativeQuery = true, value = "SELECT p.name AS patientName, w.specialty AS specialty, a.admission_date AS admissionDate, b.id AS bedId, a.admission_status AS admissionStatus " +
            "FROM patients p " +
            "INNER JOIN admission_log a ON p.id = a.patient_id " +
            "INNER JOIN beds b ON a.bed_id = b.id " +
            "INNER JOIN rooms r ON b.room_id = r.id " +
            "INNER JOIN wards w ON r.ward_id = w.id " +
            "WHERE p.id = :patientId ")
    Page<PatientHistoryProjection> patientHistory(Long patientId, Pageable pageable);

    boolean existsByCpf(String cpf);

}
