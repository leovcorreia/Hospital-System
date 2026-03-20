package com.hospital.hospital.dto.patient;

import com.hospital.hospital.projections.PatientIdProjection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Optional;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientIdDTO {

    private String hospitalName;
    private String specialty;
    private String roomCode;
    private String patientName;
    private LocalDateTime admissionDate;

    public PatientIdDTO(PatientIdProjection patientIdProjection) {
        this.hospitalName = patientIdProjection.getHospitalName();
        this.specialty = patientIdProjection.getSpecialty();
        this.roomCode = patientIdProjection.getRoomCode();
        this.patientName = patientIdProjection.getPatientName();
        this.admissionDate = patientIdProjection.getAdmissionDate();
    }
}
