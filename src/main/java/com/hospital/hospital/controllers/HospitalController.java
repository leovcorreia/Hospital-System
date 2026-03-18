package com.hospital.hospital.controllers;

import com.hospital.hospital.dto.hospital.HospitalByIdDTO;
import com.hospital.hospital.dto.hospital.HospitalDTO;
import com.hospital.hospital.dto.hospital.HospitalRequestDTO;
import com.hospital.hospital.dto.hospital.HospitalResponseDTO;
import com.hospital.hospital.dto.ward.WardByIdDTO;
import com.hospital.hospital.dto.ward.WardDTO;
import com.hospital.hospital.dto.ward.WardRequestDTO;
import com.hospital.hospital.dto.ward.WardResponseDTO;
import com.hospital.hospital.services.HospitalService;
import com.hospital.hospital.services.WardService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/hospitals")
public class HospitalController {

    public HospitalController() {}

    @Autowired
    private HospitalService hospitalService;

    @GetMapping
    public ResponseEntity<Page<HospitalDTO>> findAll(
            Pageable pageable) {

        Page<HospitalDTO> dto;

        dto = hospitalService.findAll(pageable);

        return ResponseEntity.ok(dto);

    }

    @GetMapping("/{id}")
    public ResponseEntity<HospitalByIdDTO> findById(@PathVariable Long id) {
        HospitalByIdDTO dto = hospitalService.findById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<HospitalResponseDTO> insert(
            @Valid @RequestBody HospitalRequestDTO dto) {

        HospitalResponseDTO response = hospitalService.insert(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HospitalResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody HospitalRequestDTO dto) {

        HospitalResponseDTO response = hospitalService.update(id, dto);
        return ResponseEntity.ok(response);
    }

}
