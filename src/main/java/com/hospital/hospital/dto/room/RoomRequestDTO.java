package com.hospital.hospital.dto.room;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoomRequestDTO {

    // COLOCAR VALIDAÇÕES DPS!

    private String room_code;

    private String status;

    private Integer bed_quantity;

    // FAZER MÉTHOD DA LISTA DOS LEITOS

}
