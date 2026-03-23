package com.hospital.hospital.services;

import com.hospital.hospital.dto.room.RoomByIdDTO;
import com.hospital.hospital.dto.room.RoomDTO;
import com.hospital.hospital.dto.room.RoomRequestDTO;
import com.hospital.hospital.dto.room.RoomResponseDTO;
import com.hospital.hospital.entities.Room;
import com.hospital.hospital.entities.Ward;
import com.hospital.hospital.repositories.BedRepository;
import com.hospital.hospital.repositories.RoomRepository;
import com.hospital.hospital.repositories.WardRepository;
import com.hospital.hospital.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private WardRepository wardRepository;

    @Autowired
    private BedRepository bedRepository;

    @Transactional(readOnly = true)
    public Page<RoomDTO> findAll(Pageable pageable) {
        Page<Room> result = roomRepository.findAll(pageable);
        return result.map(x -> new RoomDTO(x));
    }

    @Transactional(readOnly = true)
    public RoomByIdDTO findById(Long id) {
        Room entity = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));

        return new RoomByIdDTO(entity);
    }

    @Transactional
    public RoomResponseDTO insert(RoomRequestDTO dto) {
        Room entity = new Room();
        copyDtoToEntity(dto, entity);
        entity = roomRepository.save(entity);
        return new RoomResponseDTO(entity);
    }

    @Transactional
    public RoomResponseDTO update(Long id, RoomRequestDTO dto) {
        try {
            Room entity = roomRepository.getReferenceById(id);
            copyDtoToEntity(dto, entity);
            entity = roomRepository.save(entity);
            return new RoomResponseDTO(entity);
        }
        catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Room not found");
        }
    }

    private void copyDtoToEntity(RoomRequestDTO dto, Room entity) {
        entity.setRoom_code(dto.getRoom_code());
        entity.setStatus(dto.getStatus());
        entity.setBed_quantity(dto.getBed_quantity());

        Ward ward = wardRepository.findById(dto.getWardId())
                        .orElseThrow(() -> new ResourceNotFoundException("Ward not found (ID: " + dto.getWardId() + ")"));

        entity.setWard(ward);
    }

    // could be used later
    private void updateRoomStatus(Room room) {

        long freeBeds = bedRepository.countNotOccupiedBeds(room.getId());

        if (freeBeds == 0) {
            room.setStatus("UNAVAILABLE");
        } else {
            room.setStatus("AVAILABLE");
        }
    }

}
