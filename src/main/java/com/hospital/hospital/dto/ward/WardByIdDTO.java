package com.hospital.hospital.dto.ward;

import com.hospital.hospital.dto.hospital.HospitalDTO;
import com.hospital.hospital.entities.Ward;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WardByIdDTO {

    private String specialty;
    private Integer room_quantity;
    private HospitalDTO hospital;

    public WardByIdDTO(Ward entity) {
        this.specialty = entity.getSpecialty();
        this.room_quantity = entity.getRoom_quantity();

        HospitalDTO hospitalDTO = new HospitalDTO(entity.getHospital());
        this.hospital = hospitalDTO;
    }
}
