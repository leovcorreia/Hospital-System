package com.hospital.hospital.projections;

public interface RoomsWithBedAvailableProjection {

    String getRoomCode();
    Long getRoomId();
    Integer getBedsAvailable();


}
