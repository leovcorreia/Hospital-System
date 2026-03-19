package com.hospital.hospital.dto.ward;

import com.hospital.hospital.dto.hospital.HospitalDTO;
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
public class WardRequestDTO {

    // COLOCAR VALIDAÇÕES DPS!

    private String specialty;

    @PositiveOrZero(message = "Room quantity must be positive or zero")
    private Integer room_quantity;

    private HospitalDTO hospital;

    public WardRequestDTO(Ward entity) {
        this.specialty = entity.getSpecialty();
        this.room_quantity = entity.getRoom_quantity();

        HospitalDTO hospitalDTO = new HospitalDTO(entity.getHospital());
        this.hospital = hospitalDTO;
    }

}
