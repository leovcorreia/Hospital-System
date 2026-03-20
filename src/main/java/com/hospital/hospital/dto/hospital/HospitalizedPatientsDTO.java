package com.hospital.hospital.dto.hospital;

import com.hospital.hospital.entities.Hospital;
import com.hospital.hospital.projections.HospitalizedPatientsProjection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HospitalizedPatientsDTO {

    private String patientName;
    private String specialty;
    private LocalDateTime admissionDate;
    private Integer daysInHospital;

    public HospitalizedPatientsDTO(HospitalizedPatientsProjection hospitalizedPatientsProjection) {
        this.patientName = hospitalizedPatientsProjection.getPatientName();
        this.specialty = hospitalizedPatientsProjection.getSpecialty();
        this.admissionDate = hospitalizedPatientsProjection.getAdmissionDate();
        this.daysInHospital = hospitalizedPatientsProjection.getDaysInHospital();
    }

}
