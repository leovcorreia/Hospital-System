package com.hospital.hospital.services;

import com.hospital.hospital.dto.hospital.HospitalByIdDTO;
import com.hospital.hospital.dto.hospital.HospitalDTO;
import com.hospital.hospital.dto.hospital.HospitalRequestDTO;
import com.hospital.hospital.dto.hospital.HospitalResponseDTO;
import com.hospital.hospital.entities.Hospital;
import com.hospital.hospital.repositories.HospitalRepository;
import com.hospital.hospital.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HospitalService {

    @Autowired
    private HospitalRepository hospitalRepository;

    @Transactional(readOnly = true)
    public Page<HospitalDTO> findAll(Pageable pageable) {
        Page<Hospital> result = hospitalRepository.findAll(pageable);
        return result.map(x -> new HospitalDTO(x));
    }

    @Transactional(readOnly = true)
    public HospitalByIdDTO findById(Long id) {
        Hospital entity = hospitalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hospital not found"));

        return new HospitalByIdDTO(entity);
    }

    @Transactional
    public HospitalResponseDTO insert(HospitalRequestDTO dto) {
        Hospital entity = new Hospital();
        copyDtoToEntity(dto, entity);
        entity = hospitalRepository.save(entity);
        return new HospitalResponseDTO(entity);
    }

    @Transactional
    public HospitalResponseDTO update(Long id, HospitalRequestDTO dto) {
        try {
            Hospital entity = hospitalRepository.getReferenceById(id);
            copyDtoToEntity(dto, entity);
            entity = hospitalRepository.save(entity);
            return new HospitalResponseDTO(entity);
        }
        catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Hospital not found");
        }
    }

    private void copyDtoToEntity(HospitalRequestDTO dto, Hospital entity) {
        entity.setName(dto.getName());
        entity.setPhone(dto.getPhone());

        if (hospitalRepository.existsByCnpj(dto.getCnpj())) {
            throw new IllegalArgumentException("CNPJ already registered");
        } else {
            entity.setCnpj(dto.getCnpj());
        }

        entity.setWard_quantity(dto.getWard_quantity());
    }

}
