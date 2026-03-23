package com.hospital.hospital.projections;

import com.hospital.hospital.entities.AdmissionStatus;

import java.time.LocalDateTime;

public interface PatientHistoryProjection {

    String getPatientName();
    String getSpecialty();
    LocalDateTime getAdmissionDate();
    Long getBedId();
    AdmissionStatus getAdmissionStatus();

}
