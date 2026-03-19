package com.hospital.hospital.controllers;

import com.hospital.hospital.dto.patient.PatientByIdDTO;
import com.hospital.hospital.dto.patient.PatientDTO;
import com.hospital.hospital.dto.patient.PatientRequestDTO;
import com.hospital.hospital.dto.patient.PatientResponseDTO;
import com.hospital.hospital.services.PatientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/patients")
public class PatientController {

    public PatientController() {}

    @Autowired
    private PatientService patientService;

    @GetMapping
    public ResponseEntity<Page<PatientDTO>> findAll(
            Pageable pageable) {

        Page<PatientDTO> dto;

        dto = patientService.findAll(pageable);

        return ResponseEntity.ok(dto);

    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientByIdDTO> findById(@PathVariable Long id) {
        PatientByIdDTO dto = patientService.findById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<PatientResponseDTO> insert(
            @Valid @RequestBody PatientRequestDTO dto) {

        PatientResponseDTO response = patientService.insert(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody PatientRequestDTO dto) {

        PatientResponseDTO response = patientService.update(id, dto);
        return ResponseEntity.ok(response);
    }

}
