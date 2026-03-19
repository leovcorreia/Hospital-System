package com.hospital.hospital.dto.bed;

import com.hospital.hospital.dto.room.RoomDTO;
import com.hospital.hospital.entities.BedStatus;
import com.hospital.hospital.entities.Room;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BedRequestDTO {

    private Integer bed_number;
    private BedStatus status;
    private Room room;

}
