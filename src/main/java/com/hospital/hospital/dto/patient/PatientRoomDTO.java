package com.hospital.hospital.dto.patient;

import com.hospital.hospital.entities.BedStatus;
import com.hospital.hospital.projections.BedsProjection;
import com.hospital.hospital.projections.PatientRoomProjection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientRoomDTO {

    private Long roomId;
    private String roomCode;
    private String specialty;
    private String hospitalName;
    private Integer bedNumber;

    public PatientRoomDTO(PatientRoomProjection patientRoomProjection) {
        this.roomId = patientRoomProjection.getRoomId();
        this.roomCode = patientRoomProjection.getRoomCode();
        this.specialty = patientRoomProjection.getSpecialty();
        this.hospitalName = patientRoomProjection.getHospitalName();
        this.bedNumber = patientRoomProjection.getBedNumber();
    }
}
