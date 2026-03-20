package com.hospital.hospital.projections;

import java.time.LocalDateTime;

public interface PatientHistoryProjection {

    String getPatientName();
    String getSpecialty();
    LocalDateTime getAdmissionDate();

}
