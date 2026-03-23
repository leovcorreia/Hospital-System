package com.hospital.hospital.dto.patient;

import com.hospital.hospital.entities.Patient;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientRequestDTO {

    private String name;
    private String phone;

    @Size(min = 11, max = 11, message = "CPF must have 11 digits")
    private String cpf;

    public PatientRequestDTO(Patient entity) {
        this.name = entity.getName();
        this.phone = entity.getPhone();
        this.cpf = entity.getCpf();
    }

}
