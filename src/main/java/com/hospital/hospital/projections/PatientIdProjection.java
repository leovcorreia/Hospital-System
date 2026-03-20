package com.hospital.hospital.projections;

import java.time.LocalDateTime;

public interface PatientIdProjection {

    String getHospitalName();
    String getSpecialty();
    String getRoomCode();
    String getPatientName();
    LocalDateTime getAdmissionDate();

}
