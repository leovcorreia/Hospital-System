package com.hospital.hospital.dto.room;

import com.hospital.hospital.projections.RoomQuantityBySpecialtyProjection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoomQuantityBySpecialtyDTO {

    private Integer roomsAvailable;
    private Integer roomsUnavailable;
    private Long roomTotalQuantity;
    private String specialty;

    public RoomQuantityBySpecialtyDTO(RoomQuantityBySpecialtyProjection projection) {
        this.roomsAvailable = projection.getRoomsAvailable();
        this.roomsUnavailable = projection.getRoomsUnavailable();
        this.roomTotalQuantity = projection.getRoomTotalQuantity();
        this.specialty = projection.getSpecialty();
    }

}
