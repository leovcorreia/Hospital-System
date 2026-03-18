package com.hospital.hospital.services;

import com.hospital.hospital.dto.bed.BedByIdDTO;
import com.hospital.hospital.dto.bed.BedDTO;
import com.hospital.hospital.dto.bed.BedRequestDTO;
import com.hospital.hospital.dto.bed.BedResponseDTO;
import com.hospital.hospital.dto.room.RoomByIdDTO;
import com.hospital.hospital.dto.room.RoomDTO;
import com.hospital.hospital.dto.room.RoomRequestDTO;
import com.hospital.hospital.dto.room.RoomResponseDTO;
import com.hospital.hospital.entities.Bed;
import com.hospital.hospital.entities.Room;
import com.hospital.hospital.repositories.RoomRepository;
import com.hospital.hospital.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class RoomService {

    private RoomRepository roomRepository;

    @Transactional(readOnly = true)
    public Page<RoomDTO> findAll(Pageable pageable) {
        Page<Room> result = roomRepository.findAll(pageable);
        return result.map(x -> new RoomDTO(x));
    }

    @Transactional(readOnly = true)
    public RoomByIdDTO findById(Long id) {
        Room entity = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Quarto não encontrado"));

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
            throw new ResourceNotFoundException("Quarto não encontrado");
        }
    }

    private void copyDtoToEntity(RoomRequestDTO dto, Room entity) {
        entity.setRoom_code(dto.getRoom_code());
        entity.setStatus(dto.getStatus());
        entity.setBed_quantity(dto.getBed_quantity());
    }

}
