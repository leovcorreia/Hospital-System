package com.hospital.hospital.controllers;

import com.hospital.hospital.dto.bed.BedByIdDTO;
import com.hospital.hospital.dto.bed.BedDTO;
import com.hospital.hospital.dto.bed.BedRequestDTO;
import com.hospital.hospital.dto.bed.BedResponseDTO;
import com.hospital.hospital.dto.room.RoomByIdDTO;
import com.hospital.hospital.dto.room.RoomDTO;
import com.hospital.hospital.dto.room.RoomRequestDTO;
import com.hospital.hospital.dto.room.RoomResponseDTO;
import com.hospital.hospital.services.BedService;
import com.hospital.hospital.services.RoomService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/rooms")
public class RoomController {

    public RoomController() {}

    @Autowired
    private RoomService roomService;

    @GetMapping
    public ResponseEntity<Page<RoomDTO>> findAll(
            Pageable pageable) {

        Page<RoomDTO> dto;

        dto = roomService.findAll(pageable);

        return ResponseEntity.ok(dto);

    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomByIdDTO> findById(@PathVariable Long id) {
        RoomByIdDTO dto = roomService.findById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<RoomResponseDTO> insert(
            @Valid @RequestBody RoomRequestDTO dto) {

        RoomResponseDTO response = roomService.insert(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody RoomRequestDTO dto) {

        RoomResponseDTO response = roomService.update(id, dto);
        return ResponseEntity.ok(response);
    }

}
