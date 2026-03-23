package com.hospital.hospital.dto.bed;

import com.hospital.hospital.entities.BedStatus;
import com.hospital.hospital.projections.BedsProjection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BedReportDTO {

    private Long id;
    private Integer bedNumber;
    private BedStatus status;
    private Long roomId;
    private String hospitalName;
    private String specialty;

    public BedReportDTO(BedsProjection bedsProjection) {
        this.id = bedsProjection.getId();
        this.bedNumber = bedsProjection.getBedNumber();
        this.status = bedsProjection.getStatus();
        this.roomId = bedsProjection.getRoomId();
        this.hospitalName = bedsProjection.getHospitalName();
        this.specialty = bedsProjection.getSpecialty();
    }
}
