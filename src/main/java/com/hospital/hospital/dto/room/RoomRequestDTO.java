package com.hospital.hospital.dto.room;

import com.hospital.hospital.dto.ward.WardDTO;
import com.hospital.hospital.entities.Ward;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoomRequestDTO {

    private String room_code;
    private String status;
    private Integer bed_quantity;
    private Long wardId;

}