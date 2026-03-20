package com.hospital.hospital.dto.hospital;

import com.hospital.hospital.entities.Hospital;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HospitalRequestDTO {

    private String name;
    private String phone;

    @Size(min = 13, max = 15, message = "CNPJ must have 14 digits")
    private String cnpj;

    private Integer ward_quantity;

    public HospitalRequestDTO(Hospital entity) {
        this.name = entity.getName();
        this.phone = entity.getPhone();
        this.cnpj = entity.getCnpj();
        this.ward_quantity = entity.getWard_quantity();
    }

}
