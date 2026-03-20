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

    private String specialty;
    private Integer room_quantity;
    private Long hospitalId;

}
