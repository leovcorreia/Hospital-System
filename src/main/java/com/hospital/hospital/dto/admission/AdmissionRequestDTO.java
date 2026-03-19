package com.hospital.hospital.dto.admission;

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
public class AdmissionRequestDTO {

    private Bed bed;

    private Patient patient;

    private LocalDateTime admission_date;

    private AdmissionStatus admission_status;

}
