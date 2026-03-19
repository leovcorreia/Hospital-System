package com.hospital.hospital.dto.room;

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

    // COLOCAR VALIDAÇÕES DPS!

    private String room_code;

    private String status;

    private Ward ward;

    @PositiveOrZero(message = "Bed quantity must be positive or zero")
    private Integer bed_quantity;

    // FAZER MÉTHOD DA LISTA DOS LEITOS?

}
