package com.hospital.hospital.dto.patient;

import com.hospital.hospital.entities.Patient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientByIdDTO {

    private Long id;
    private String name;
    private String phone;
    private String cpf;

    public PatientByIdDTO(Patient entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.phone = entity.getPhone();
        this.cpf = entity.getCpf();
    }

}
