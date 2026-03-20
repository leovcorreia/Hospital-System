package com.hospital.hospital.projections;

import java.time.LocalDateTime;
import java.util.Date;

public interface HospitalizedPatientsProjection {

    String getPatientName();
    String getSpecialty();
    LocalDateTime getAdmissionDate();
    Integer getDaysInHospital();

}
