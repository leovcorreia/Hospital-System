package com.hospital.hospital.projections;

public interface PatientRoomProjection {

    Long getRoomId();
    String getRoomCode();
    String getSpecialty();
    String getHospitalName();
    Integer getBedNumber();

}
