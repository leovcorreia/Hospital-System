package com.hospital.hospital.services;

import com.hospital.hospital.dto.bed.BedByIdDTO;
import com.hospital.hospital.dto.bed.BedDTO;
import com.hospital.hospital.dto.bed.BedRequestDTO;
import com.hospital.hospital.dto.bed.BedResponseDTO;
import com.hospital.hospital.entities.Bed;
import com.hospital.hospital.entities.BedStatus;
import com.hospital.hospital.entities.Room;
import com.hospital.hospital.repositories.BedRepository;
import com.hospital.hospital.repositories.RoomRepository;
import com.hospital.hospital.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BedService {

    @Autowired
    private BedRepository bedRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private RoomService roomService;

    @Transactional(readOnly = true)
    public Page<BedDTO> findAll(Pageable pageable) {
        Page<Bed> result = bedRepository.findAll(pageable);
        return result.map(x -> new BedDTO(x));
    }

    @Transactional(readOnly = true)
    public BedByIdDTO findById(Long id) {
        Bed entity = bedRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leito não encontrado"));

        return new BedByIdDTO(entity);
    }

    @Transactional
    public BedResponseDTO insert(BedRequestDTO dto) {
        Bed entity = new Bed();
        copyDtoToEntity(dto, entity);
        entity = bedRepository.save(entity);
        return new BedResponseDTO(entity);
    }


    @Transactional
    public BedResponseDTO update(Long id, BedRequestDTO dto) {
        try {
            Bed entity = bedRepository.getReferenceById(id);
            copyDtoToEntity(dto, entity);
            entity = bedRepository.save(entity);
            return new BedResponseDTO(entity);
        }
        catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Leito não encontrado");
        }
    }

    private void copyDtoToEntity(BedRequestDTO dto, Bed entity) {

        Room room = roomRepository.findById(dto.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("Room not found (ID: " + dto.getRoomId()+ ")"));

        entity.setBed_number(dto.getBed_number());
        entity.setStatus(BedStatus.UNOCCUPIED);

        entity.setRoom(room);
        roomService.updateRoomStatus(room);
    }

}
