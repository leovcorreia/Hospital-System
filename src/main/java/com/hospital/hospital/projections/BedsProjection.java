package com.hospital.hospital.projections;

import com.hospital.hospital.entities.BedStatus;

public interface BedsProjection {

    Long getId();
    Integer getBedNumber();
    BedStatus getStatus();
    Long getRoomId();
    String getHospitalName();
    String getSpecialty();

}
