package com.hospital.hospital.projections;

public interface RoomQuantityBySpecialtyProjection {

    Integer getRoomsAvailable();
    Integer getRoomsUnavailable();
    Long getRoomTotalQuantity();
    String getSpecialty();

}
