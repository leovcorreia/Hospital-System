package com.hospital.hospital.controllers;

import com.hospital.hospital.dto.admission.AdmissionByIdDTO;
import com.hospital.hospital.dto.admission.AdmissionDTO;
import com.hospital.hospital.dto.admission.AdmissionRequestDTO;
import com.hospital.hospital.dto.admission.AdmissionResponseDTO;
import com.hospital.hospital.dto.bed.BedByIdDTO;
import com.hospital.hospital.dto.bed.BedDTO;
import com.hospital.hospital.dto.bed.BedRequestDTO;
import com.hospital.hospital.dto.bed.BedResponseDTO;
import com.hospital.hospital.services.AdmissionService;
import com.hospital.hospital.services.BedService;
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
public class AdmissionController {

    public AdmissionController() {}

    @Autowired
    private AdmissionService admissionService;

    @GetMapping
    public ResponseEntity<Page<AdmissionDTO>> findAll(
            Pageable pageable) {

        Page<AdmissionDTO> dto;

        dto = admissionService.findAll(pageable);

        return ResponseEntity.ok(dto);

    }

    @GetMapping("/{id}")
    public ResponseEntity<AdmissionByIdDTO> findById(@PathVariable Long id) {
        AdmissionByIdDTO dto = admissionService.findById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<AdmissionResponseDTO> hospitalization(
            @Valid @RequestBody AdmissionRequestDTO dto) {

        AdmissionResponseDTO response = admissionService.hospitalization(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @PostMapping
    public ResponseEntity<AdmissionResponseDTO> discharge(
            @Valid @RequestBody AdmissionRequestDTO dto) {

        AdmissionResponseDTO response = admissionService.discharge(dto);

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

        AdmissionResponseDTO response = admissionService.update(id, dto);
        return ResponseEntity.ok(response);
    }
     */

}
