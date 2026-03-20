package com.hospital.hospital.dto.bed;

import com.hospital.hospital.dto.room.RoomDTO;
import com.hospital.hospital.entities.AdmissionStatus;
import com.hospital.hospital.entities.Bed;
import com.hospital.hospital.entities.BedStatus;
import com.hospital.hospital.projections.BedHistoryProjection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BedHistoryDTO {

    private Integer bedNumber;
    private String patientName;
    private LocalDateTime admissionDate;
    private AdmissionStatus admissionStatus;

    public BedHistoryDTO(BedHistoryProjection bedHistoryProjection) {
        this.bedNumber = bedHistoryProjection.getBedNumber();
        this.patientName = bedHistoryProjection.getPatientName();
        this.admissionDate = bedHistoryProjection.getAdmissionDate();
        this.admissionStatus = bedHistoryProjection.getAdmissionStatus();
    }
}
