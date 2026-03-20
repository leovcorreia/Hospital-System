package com.hospital.hospital.dto.bed;

import com.hospital.hospital.dto.room.RoomDTO;
import com.hospital.hospital.entities.Bed;
import com.hospital.hospital.entities.BedStatus;
import com.hospital.hospital.projections.BedsProjection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BedDTO {

    private Long id;
    private Integer bed_number;
    private BedStatus status;
    private RoomDTO room;

    public BedDTO(Bed entity) {
        this.id = entity.getId();
        this.bed_number = entity.getBed_number();
        this.status = entity.getStatus();

        RoomDTO roomDTO = new RoomDTO(entity.getRoom());
        this.room = roomDTO;
    }

}
