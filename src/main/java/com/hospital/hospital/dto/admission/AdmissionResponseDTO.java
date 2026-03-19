package com.hospital.hospital.dto.admission;

import com.hospital.hospital.entities.AdmissionLog;
import com.hospital.hospital.entities.AdmissionStatus;
import com.hospital.hospital.entities.Bed;
import com.hospital.hospital.entities.Patient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AdmissionResponseDTO {

    private Long id;

    private Bed bed;

    private Patient patient;

    private LocalDateTime admission_date;

    private AdmissionStatus admission_status;

    public AdmissionResponseDTO(AdmissionLog entity) {
        this.id = entity.getId();
        this.bed = entity.getBed();
        this.patient = entity.getPatient();
        this.admission_date = entity.getAdmission_date();
        this.admission_status = entity.getAdmission_status();
    }
}
