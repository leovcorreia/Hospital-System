package com.hospital.hospital.controllers;

import com.hospital.hospital.dto.admission.AdmissionByIdDTO;
import com.hospital.hospital.dto.admission.AdmissionDTO;
import com.hospital.hospital.dto.admission.AdmissionRequestDTO;
import com.hospital.hospital.dto.admission.AdmissionResponseDTO;
import com.hospital.hospital.dto.bed.BedDTO;
import com.hospital.hospital.dto.bed.BedReportDTO;
import com.hospital.hospital.dto.patient.PatientRoomDTO;
import com.hospital.hospital.services.AdmissionLogService;
import com.hospital.hospital.services.ReportsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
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
            @RequestParam(required = true) Long patientId,
            Pageable pageable) {

        Optional<PatientRoomDTO> dto;

        if (patientId != null) {
            dto = reportsService.patientRoom(patientId, pageable);
        } else {
            dto = null;
        }

        return ResponseEntity.ok(dto);
    }

}
