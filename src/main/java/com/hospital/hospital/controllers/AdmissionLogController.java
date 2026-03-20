package com.hospital.hospital.controllers;

import com.hospital.hospital.dto.admission.AdmissionByIdDTO;
import com.hospital.hospital.dto.admission.AdmissionDTO;
import com.hospital.hospital.dto.admission.AdmissionRequestDTO;
import com.hospital.hospital.dto.admission.AdmissionResponseDTO;
import com.hospital.hospital.services.AdmissionLogService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/admissions")
public class AdmissionLogController {

    public AdmissionLogController() {}

    @Autowired
    private AdmissionLogService admissionLogService;

    @GetMapping
    public ResponseEntity<Page<AdmissionDTO>> findAll(
            Pageable pageable) {

        Page<AdmissionDTO> dto;

        dto = admissionLogService.findAll(pageable);

        return ResponseEntity.ok(dto);

    }

    @GetMapping("/{id}")
    public ResponseEntity<AdmissionByIdDTO> findById(@PathVariable Long id) {
        AdmissionByIdDTO dto = admissionLogService.findById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/hospitalizations")
    public ResponseEntity<AdmissionResponseDTO> hospitalization(
            @Valid @RequestBody AdmissionRequestDTO dto) {

        AdmissionResponseDTO response = admissionLogService.hospitalization(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @PostMapping("/discharges")
    public ResponseEntity<AdmissionResponseDTO> discharge(
            @Valid @RequestBody AdmissionRequestDTO dto) {

        AdmissionResponseDTO response = admissionLogService.discharge(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    /*
    @PutMapping("/{id}")
    public ResponseEntity<AdmissionResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody AdmissionRequestDTO dto) {

        AdmissionResponseDTO response = admissionLogService.update(id, dto);
        return ResponseEntity.ok(response);
    }
     */

}
