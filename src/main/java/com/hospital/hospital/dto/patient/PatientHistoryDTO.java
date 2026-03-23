package com.hospital.hospital.dto.patient;

import com.hospital.hospital.entities.AdmissionStatus;
import com.hospital.hospital.projections.PatientHistoryProjection;
import com.hospital.hospital.projections.PatientRoomProjection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientHistoryDTO {

    private String patientName;
    private String specialty;
    private LocalDateTime admissionDate;
    private Long bedId;
    private AdmissionStatus admissionStatus;

    public PatientHistoryDTO(PatientHistoryProjection patientHistoryProjection) {
        this.patientName = patientHistoryProjection.getPatientName();
        this.specialty = patientHistoryProjection.getSpecialty();
        this.admissionDate = patientHistoryProjection.getAdmissionDate();
        this.bedId = patientHistoryProjection.getBedId();
        this.admissionStatus = patientHistoryProjection.getAdmissionStatus();
    }
}
