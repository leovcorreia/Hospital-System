package com.hospital.hospital.repositories;

import com.hospital.hospital.entities.Bed;
import com.hospital.hospital.projections.BedHistoryProjection;
import com.hospital.hospital.projections.BedsProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BedRepository extends JpaRepository<Bed, Long> {

    @Query(nativeQuery = true, value = "SELECT b.id AS id, b.bed_number AS bedNumber, b.status AS status, r.id AS roomId, h.name AS hospitalName, w.specialty AS specialty " +
            "FROM beds b " +
            "INNER JOIN rooms r ON b.room_id = r.id " +
            "INNER JOIN wards w ON r.ward_id = w.id " +
            "INNER JOIN hospitals h ON w.hospital_id = h.id " +
            "WHERE UPPER(w.specialty) LIKE CONCAT('%', UPPER(:specialty), '%') " +
            "AND UPPER(b.status) LIKE 'UNOCCUPIED' ")
    Page<BedsProjection> bedsAvailableBySpecialty(String specialty, Pageable pageable);

    @Query(nativeQuery = true, value = "SELECT b.bed_number AS bedNumber, p.name AS patientName, a.admission_date AS admissionDate, a.admission_status AS admissionStatus " +
            "FROM beds b " +
            "INNER JOIN rooms r ON b.room_id = r.id " +
            "INNER JOIN wards w ON r.ward_id = w.id " +
            "INNER JOIN hospitals h ON w.hospital_id = h.id " +
            "INNER JOIN admission_log a ON b.id = a.bed_id " +
            "INNER JOIN patients p ON a.patient_id = p.id " +
            "WHERE b.id = :bedId ")
    List<BedHistoryProjection> bedHistory(Long bedId);

    @Query("SELECT COUNT(b) FROM Bed b WHERE b.room.id = :roomId AND b.status <> 'OCCUPIED'")
    long countNotOccupiedBeds(Long roomId);

}
