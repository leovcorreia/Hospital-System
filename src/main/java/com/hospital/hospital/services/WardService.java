package com.hospital.hospital.services;

import com.hospital.hospital.dto.ward.WardByIdDTO;
import com.hospital.hospital.dto.ward.WardDTO;
import com.hospital.hospital.dto.ward.WardRequestDTO;
import com.hospital.hospital.dto.ward.WardResponseDTO;
import com.hospital.hospital.entities.Hospital;
import com.hospital.hospital.entities.Ward;
import com.hospital.hospital.repositories.HospitalRepository;
import com.hospital.hospital.repositories.WardRepository;
import com.hospital.hospital.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WardService {

    @Autowired
    private WardRepository wardRepository;

    @Autowired
    private HospitalRepository hospitalRepository;

    @Transactional(readOnly = true)
    public Page<WardDTO> findAll(Pageable pageable) {
        Page<Ward> result = wardRepository.findAll(pageable);
        return result.map(x -> new WardDTO(x));
    }

    @Transactional(readOnly = true)
    public WardByIdDTO findById(Long id) {
        Ward entity = wardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ward not found"));

        return new WardByIdDTO(entity);
    }

    @Transactional
    public WardResponseDTO insert(WardRequestDTO dto) {
        Ward entity = new Ward();
        copyDtoToEntity(dto, entity);
        entity = wardRepository.save(entity);
        return new WardResponseDTO(entity);
    }

    @Transactional
    public WardResponseDTO update(Long id, WardRequestDTO dto) {
        try {
            Ward entity = wardRepository.getReferenceById(id);
            copyDtoToEntity(dto, entity);
            entity = wardRepository.save(entity);
            return new WardResponseDTO(entity);
        }
        catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Ward not found");
        }
    }

    private void copyDtoToEntity(WardRequestDTO dto, Ward entity) {
        entity.setSpecialty(dto.getSpecialty());
        entity.setRoom_quantity(dto.getRoom_quantity());

        Hospital hospital = hospitalRepository.findById(dto.getHospital().getId())
                        .orElseThrow(() -> new ResourceNotFoundException("Hospital not found (ID: " + dto.getHospital().getId() + ")"));

        entity.setHospital(hospital);

    }

}
