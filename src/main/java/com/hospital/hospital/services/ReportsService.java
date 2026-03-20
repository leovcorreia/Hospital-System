package com.hospital.hospital.services;

import com.hospital.hospital.dto.bed.*;
import com.hospital.hospital.dto.patient.PatientRoomDTO;
import com.hospital.hospital.entities.Bed;
import com.hospital.hospital.entities.BedStatus;
import com.hospital.hospital.entities.Room;
import com.hospital.hospital.projections.BedsProjection;
import com.hospital.hospital.projections.PatientRoomProjection;
import com.hospital.hospital.repositories.BedRepository;
import com.hospital.hospital.repositories.PatientRepository;
import com.hospital.hospital.repositories.RoomRepository;
import com.hospital.hospital.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ReportsService {

    @Autowired
    private BedRepository bedRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Transactional
    public Page<BedReportDTO> bedsAvailableBySpecialty(String specialty, Pageable pageable) {
        Page<BedsProjection> result = bedRepository.bedsAvailableBySpecialty(specialty, pageable);
        Page<BedReportDTO> dto = result.map(BedReportDTO::new);

        return dto;
    }

    @Transactional
    public Optional<PatientRoomDTO> patientRoom(Long patientId, Pageable pageable) {
        Optional<PatientRoomProjection> result = patientRepository.patientRoom(patientId, pageable);
        Optional<PatientRoomDTO> dto = result.map(PatientRoomDTO::new);

        return dto;
    }

}
