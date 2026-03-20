package com.hospital.hospital.projections;

import com.hospital.hospital.entities.AdmissionStatus;

import java.time.LocalDateTime;

public interface BedHistoryProjection {

     Integer getBedNumber();
     String getPatientName();
     LocalDateTime getAdmissionDate();
     AdmissionStatus getAdmissionStatus();

}
