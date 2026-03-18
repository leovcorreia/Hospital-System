package com.hospital.hospital.dto.hospital;

import com.hospital.hospital.entities.Hospital;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HospitalResponseDTO {

    private Long id;
    private String name;
    private String phone;
    private String cnpj;
    private Integer ward_quantity;

    public HospitalResponseDTO(Hospital entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.phone = entity.getPhone();
        this.cnpj = entity.getCnpj();
        this.ward_quantity = entity.getWard_quantity();
    }

}
