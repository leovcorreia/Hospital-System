package com.hospital.hospital.dto.room;

import com.hospital.hospital.dto.ward.WardDTO;
import com.hospital.hospital.entities.Room;
import com.hospital.hospital.projections.RoomsWithBedAvailableProjection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoomsWithBedAvailableDTO {

    private String roomCode;
    private Integer bedsAvailable;

    public RoomsWithBedAvailableDTO(RoomsWithBedAvailableProjection roomsWithBedAvailableProjection) {
        this.roomCode = roomsWithBedAvailableProjection.getRoomCode();
        this.bedsAvailable = roomsWithBedAvailableProjection.getBedsAvailable();
    }

}
