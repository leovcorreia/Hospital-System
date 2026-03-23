package com.hospital.hospital.controllers;

import com.hospital.hospital.dto.bed.BedHistoryDTO;
import com.hospital.hospital.dto.bed.BedReportDTO;
import com.hospital.hospital.dto.hospital.HospitalizedPatientsDTO;
import com.hospital.hospital.dto.patient.PatientHistoryDTO;
import com.hospital.hospital.dto.patient.PatientIdDTO;
import com.hospital.hospital.dto.patient.PatientRoomDTO;
import com.hospital.hospital.dto.room.RoomQuantityBySpecialtyDTO;
import com.hospital.hospital.dto.room.RoomsWithBedAvailableDTO;
import com.hospital.hospital.services.ReportsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/reports")
public class ReportsController {

    public ReportsController() {}

    @Autowired
    private ReportsService reportsService;

    @GetMapping(value = "/beds-available-by-specialty")
    public ResponseEntity<Page<BedReportDTO>> bedsAvailableBySpecialty(
            @RequestParam(required = true) String specialty,
            Pageable pageable) {

        Page<BedReportDTO> dto;

        if (specialty != null && !specialty.isBlank()) {
            dto = reportsService.bedsAvailableBySpecialty(specialty, pageable);
        } else {
            dto = null;
        }

        return ResponseEntity.ok(dto);
    }

    @GetMapping(value = "/patient-room")
    public ResponseEntity<Optional<PatientRoomDTO>> patientRoom(
            @RequestParam(required = true) Long patientId) {

        Optional<PatientRoomDTO> dto;

        if (patientId != null) {
            dto = reportsService.patientRoom(patientId);
        } else {
            dto = null;
        }

        return ResponseEntity.ok(dto);
    }

    @GetMapping(value = "/room-quantity-by-specialty")
    public ResponseEntity<RoomQuantityBySpecialtyDTO> roomQuantityBySpecialty(
            @RequestParam(required = true) String specialty) {

        RoomQuantityBySpecialtyDTO dto;

        if (specialty != null && !specialty.isBlank()) {
            dto = reportsService.roomQuantityBySpecialty(specialty);
        } else {
            dto = null;
        }

        return ResponseEntity.ok(dto);
    }

    @GetMapping(value = "/patient-id/{patientId}")
    public ResponseEntity<PatientIdDTO> patientId(
            @PathVariable Long patientId) {

        PatientIdDTO dto;

        if (patientId != null) {
            dto = reportsService.patientId(patientId);
        } else {
            dto = null;
        }

        return ResponseEntity.ok(dto);
    }

    @GetMapping(value = "/patient-history/{patientId}")
    public ResponseEntity<Page<PatientHistoryDTO>> patientHistory(
            @PathVariable Long patientId,
            Pageable pageable) {

        Page<PatientHistoryDTO> dto;

        if (patientId != null) {
            dto = reportsService.patientHistory(patientId, pageable);
        } else {
            dto = null;
        }

        return ResponseEntity.ok(dto);
    }

    @GetMapping(value = "/rooms-with-bed-available")
    public ResponseEntity<List<RoomsWithBedAvailableDTO>> roomsWithBedAvailable() {

        List<RoomsWithBedAvailableDTO> dto;

        dto = reportsService.roomsWithBedAvailable();

        return ResponseEntity.ok(dto);
    }

    @GetMapping(value = "/hospitalized-patients/{hospitalId}")
    public ResponseEntity<List<HospitalizedPatientsDTO>> hospitalizedPatients(
            @PathVariable Long hospitalId) {

        List<HospitalizedPatientsDTO> dto;

        if (hospitalId != null) {
            dto = reportsService.hospitalizedPatients(hospitalId);
        } else {
            dto = null;
        }

        return ResponseEntity.ok(dto);
    }

    @GetMapping(value = "/bed-history/{bedId}")
    public ResponseEntity<List<BedHistoryDTO>> bedHistory(
            @PathVariable Long bedId) {

        List<BedHistoryDTO> dto;

        if (bedId != null) {
            dto = reportsService.bedHistory(bedId);
        } else {
            dto = null;
        }

        return ResponseEntity.ok(dto);
    }

}
