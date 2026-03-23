package com.hospital.hospital.services;

import com.hospital.hospital.dto.patient.PatientByIdDTO;
import com.hospital.hospital.dto.patient.PatientDTO;
import com.hospital.hospital.dto.patient.PatientRequestDTO;
import com.hospital.hospital.dto.patient.PatientResponseDTO;
import com.hospital.hospital.dto.ward.WardByIdDTO;
import com.hospital.hospital.dto.ward.WardDTO;
import com.hospital.hospital.dto.ward.WardRequestDTO;
import com.hospital.hospital.dto.ward.WardResponseDTO;
import com.hospital.hospital.entities.Hospital;
import com.hospital.hospital.entities.Patient;
import com.hospital.hospital.entities.Ward;
import com.hospital.hospital.repositories.HospitalRepository;
import com.hospital.hospital.repositories.PatientRepository;
import com.hospital.hospital.repositories.WardRepository;
import com.hospital.hospital.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Transactional(readOnly = true)
    public Page<PatientDTO> findAll(Pageable pageable) {
        Page<Patient> result = patientRepository.findAll(pageable);
        return result.map(x -> new PatientDTO(x));
    }

    @Transactional(readOnly = true)
    public PatientByIdDTO findById(Long id) {
        Patient entity = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        return new PatientByIdDTO(entity);
    }

    @Transactional
    public PatientResponseDTO insert(PatientRequestDTO dto) {
        Patient entity = new Patient();
        copyDtoToEntity(dto, entity);
        entity = patientRepository.save(entity);
        return new PatientResponseDTO(entity);
    }

    @Transactional
    public PatientResponseDTO update(Long id, PatientRequestDTO dto) {
        try {
            Patient entity = patientRepository.getReferenceById(id);
            copyDtoToEntity(dto, entity);
            entity = patientRepository.save(entity);
            return new PatientResponseDTO(entity);
        }
        catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Patient not found");
        }
    }

    private void copyDtoToEntity(PatientRequestDTO dto, Patient entity) {
        entity.setName(dto.getName());
        entity.setPhone(dto.getPhone());

        if (patientRepository.existsByCpf(dto.getCpf())) {
            throw new IllegalArgumentException("CPF already registered");
        } else {
            entity.setCpf(dto.getCpf());
        }

    }

}
