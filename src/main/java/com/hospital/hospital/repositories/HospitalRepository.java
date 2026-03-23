package com.hospital.hospital.repositories;

import com.hospital.hospital.entities.Hospital;
import com.hospital.hospital.entities.Ward;
import com.hospital.hospital.projections.HospitalizedPatientsProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HospitalRepository extends JpaRepository<Hospital, Long> {

    @Query(nativeQuery = true, value =
            "SELECT " +
                    "    p.name AS patientName, " +
                    "    w.specialty AS specialty, " +
                    "    a.admission_date AS admissionDate, " +
                    "    (CURRENT_DATE - a.admission_date::date) AS daysInHospital " +
                    "FROM admission_log a " +
                    "INNER JOIN patients p ON a.patient_id = p.id " +
                    "INNER JOIN beds b ON a.bed_id = b.id " +
                    "INNER JOIN rooms r ON b.room_id = r.id " +
                    "INNER JOIN wards w ON r.ward_id = w.id " +
                    "WHERE a.admission_status = 'ADMISSION' " +
                    "AND w.hospital_id = :hospitalId " +
                    "ORDER BY w.specialty, p.name ASC ")
    List<HospitalizedPatientsProjection> hospitalizedPatients(Long hospitalId);

    boolean existsByCnpj(String cnpj);

}