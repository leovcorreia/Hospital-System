package com.hospital.hospital.controllers;

import com.hospital.hospital.dto.bed.BedByIdDTO;
import com.hospital.hospital.dto.bed.BedDTO;
import com.hospital.hospital.dto.bed.BedRequestDTO;
import com.hospital.hospital.dto.bed.BedResponseDTO;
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
@RequestMapping("/beds")
public class BedController {

    public BedController() {}

    @Autowired
    private BedService bedService;

    @GetMapping
    public ResponseEntity<Page<BedDTO>> findAll(
            Pageable pageable) {

        Page<BedDTO> dto;

        dto = bedService.findAll(pageable);

        return ResponseEntity.ok(dto);

    }

    @GetMapping("/{id}")
    public ResponseEntity<BedByIdDTO> findById(@PathVariable Long id) {
        BedByIdDTO dto = bedService.findById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<BedResponseDTO> insert(
            @Valid @RequestBody BedRequestDTO dto) {

        BedResponseDTO response = bedService.insert(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    /*
    @PutMapping("/{id}")
    public ResponseEntity<BedResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody BedRequestDTO dto) {

        BedResponseDTO response = bedService.update(id, dto);
        return ResponseEntity.ok(response);
    }
    */

}
