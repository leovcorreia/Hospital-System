package com.hospital.hospital.dto.room;

import com.hospital.hospital.dto.ward.WardDTO;
import com.hospital.hospital.entities.Room;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoomDTO {

    private Long id;
    private String room_code;
    private String status;
    private Integer bed_quantity;
    private WardDTO ward;

    public RoomDTO(Room entity) {
        this.id = entity.getId();
        this.room_code = entity.getRoom_code();
        this.status = entity.getStatus();
        this.bed_quantity = entity.getBed_quantity();
        this.ward = new WardDTO(entity.getWard());
    }
}
