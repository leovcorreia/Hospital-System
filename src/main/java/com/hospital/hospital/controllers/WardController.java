package com.hospital.hospital.controllers;

import com.hospital.hospital.dto.room.RoomByIdDTO;
import com.hospital.hospital.dto.room.RoomDTO;
import com.hospital.hospital.dto.room.RoomRequestDTO;
import com.hospital.hospital.dto.room.RoomResponseDTO;
import com.hospital.hospital.dto.ward.WardByIdDTO;
import com.hospital.hospital.dto.ward.WardDTO;
import com.hospital.hospital.dto.ward.WardRequestDTO;
import com.hospital.hospital.dto.ward.WardResponseDTO;
import com.hospital.hospital.services.RoomService;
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
@RequestMapping("/wards")
public class WardController {

    public WardController() {}

    @Autowired
    private WardService wardService;

    @GetMapping
    public ResponseEntity<Page<WardDTO>> findAll(
            Pageable pageable) {

        Page<WardDTO> dto;

        dto = wardService.findAll(pageable);

        return ResponseEntity.ok(dto);

    }

    @GetMapping("/{id}")
    public ResponseEntity<WardByIdDTO> findById(@PathVariable Long id) {
        WardByIdDTO dto = wardService.findById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<WardResponseDTO> insert(
            @Valid @RequestBody WardRequestDTO dto) {

        WardResponseDTO response = wardService.insert(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WardResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody WardRequestDTO dto) {

        WardResponseDTO response = wardService.update(id, dto);
        return ResponseEntity.ok(response);
    }

}
