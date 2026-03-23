package com.hospital.hospital.services;

import com.hospital.hospital.dto.bed.*;
import com.hospital.hospital.dto.hospital.HospitalizedPatientsDTO;
import com.hospital.hospital.dto.patient.PatientHistoryDTO;
import com.hospital.hospital.dto.patient.PatientIdDTO;
import com.hospital.hospital.dto.patient.PatientRoomDTO;
import com.hospital.hospital.dto.room.RoomQuantityBySpecialtyDTO;
import com.hospital.hospital.dto.room.RoomsWithBedAvailableDTO;
import com.hospital.hospital.projections.*;
import com.hospital.hospital.repositories.BedRepository;
import com.hospital.hospital.repositories.HospitalRepository;
import com.hospital.hospital.repositories.PatientRepository;
import com.hospital.hospital.repositories.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ReportsService {

    @Autowired
    private BedRepository bedRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private HospitalRepository hospitalRepository;

    @Transactional
    public Page<BedReportDTO> bedsAvailableBySpecialty(String specialty, Pageable pageable) {
        Page<BedsProjection> result = bedRepository.bedsAvailableBySpecialty(specialty, pageable);
        Page<BedReportDTO> dto = result.map(BedReportDTO::new);

        return dto;
    }

    @Transactional
    public Optional<PatientRoomDTO> patientRoom(Long patientId) {
        Optional<PatientRoomProjection> result = patientRepository.patientRoom(patientId);
        Optional<PatientRoomDTO> dto = result.map(PatientRoomDTO::new);

        return dto;
    }

    @Transactional
    public RoomQuantityBySpecialtyDTO roomQuantityBySpecialty(String specialty){
        RoomQuantityBySpecialtyProjection result = roomRepository.roomQuantityBySpecialty(specialty);
        RoomQuantityBySpecialtyDTO dto = new RoomQuantityBySpecialtyDTO(result);

        return dto;
    }

    @Transactional
    public PatientIdDTO patientId(Long patientId) {
        PatientIdProjection result = patientRepository.patientId(patientId);
        PatientIdDTO dto = new PatientIdDTO(result);

        return dto;
    }

    @Transactional
    public Page<PatientHistoryDTO> patientHistory(Long patientId, Pageable pageable) {
        Page<PatientHistoryProjection> result = patientRepository.patientHistory(patientId, pageable);
        Page<PatientHistoryDTO> dto = result.map(PatientHistoryDTO::new);

        return dto;
    }

    @Transactional
    public List<RoomsWithBedAvailableDTO> roomsWithBedAvailable() {
        List<RoomsWithBedAvailableProjection> result = roomRepository.roomsWithBedAvailable();
        List<RoomsWithBedAvailableDTO> dto = result.stream().map(RoomsWithBedAvailableDTO::new).toList();

        return dto;
    }

    @Transactional
    public List<HospitalizedPatientsDTO> hospitalizedPatients(Long patientId) {
        List<HospitalizedPatientsProjection> result = hospitalRepository.hospitalizedPatients(patientId);
        List<HospitalizedPatientsDTO> dto = result.stream().map(HospitalizedPatientsDTO::new).toList();

        return dto;
    }

    @Transactional
    public List<BedHistoryDTO> bedHistory(Long bedId) {
        List<BedHistoryProjection> result = bedRepository.bedHistory(bedId);
        List<BedHistoryDTO> dto = result.stream().map(BedHistoryDTO::new).toList();

        return dto;
    }

}
