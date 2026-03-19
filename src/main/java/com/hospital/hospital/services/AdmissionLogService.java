package com.hospital.hospital.services;

import com.hospital.hospital.dto.admission.AdmissionByIdDTO;
import com.hospital.hospital.dto.admission.AdmissionDTO;
import com.hospital.hospital.dto.admission.AdmissionRequestDTO;
import com.hospital.hospital.dto.admission.AdmissionResponseDTO;
import com.hospital.hospital.dto.ward.WardByIdDTO;
import com.hospital.hospital.dto.ward.WardDTO;
import com.hospital.hospital.dto.ward.WardRequestDTO;
import com.hospital.hospital.dto.ward.WardResponseDTO;
import com.hospital.hospital.entities.*;
import com.hospital.hospital.repositories.AdmissionLogRepository;
import com.hospital.hospital.repositories.HospitalRepository;
import com.hospital.hospital.repositories.WardRepository;
import com.hospital.hospital.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AdmissionLogService {

    @Autowired
    private AdmissionLogRepository admissionLogRepository;

    @Transactional(readOnly = true)
    public Page<AdmissionDTO> findAll(Pageable pageable) {
        Page<AdmissionLog> result = admissionLogRepository.findAll(pageable);
        return result.map(x -> new AdmissionDTO(x));
    }

    @Transactional(readOnly = true)
    public AdmissionByIdDTO findById(Long id) {
        AdmissionLog entity = admissionLogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admission not found"));

        return new AdmissionByIdDTO(entity);
    }

    // Entry
    @Transactional
    public AdmissionResponseDTO hospitalization(AdmissionRequestDTO dto) {
        AdmissionLog entity = new AdmissionLog();
        copyDtoToEntity(dto, entity, 1);
        entity = admissionLogRepository.save(entity);
        return new AdmissionResponseDTO(entity);
    }

    // Leave
    @Transactional
    public AdmissionResponseDTO discharge(AdmissionRequestDTO dto) {
        AdmissionLog entity = new AdmissionLog();
        copyDtoToEntity(dto, entity, 2);
        entity = admissionLogRepository.save(entity);
        return new AdmissionResponseDTO(entity);
    }

    /*
    @Transactional
    public AdmissionResponseDTO update(Long id, AdmissionRequestDTO dto) {
        try {
            AdmissionLog entity = admissionLogRepository.getReferenceById(id);
            copyDtoToEntity(dto, entity);
            entity = admissionLogRepository.save(entity);
            return new AdmissionResponseDTO(entity);
        }
        catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Admission not found");
        }
    }
     */

    private void copyDtoToEntity(AdmissionRequestDTO dto, AdmissionLog entity, Integer code) {

        Bed bed = dto.getBed();

        if (code == 2) {
            bed.setStatus(BedStatus.IN_PREPARATION);
        }

        if ((bed != null) && (bed.getStatus() == BedStatus.OCCUPIED)) {
            throw new IllegalArgumentException("This bed is already occupied.");
        } else if ((bed != null) && (bed.getStatus() == BedStatus.UNOCCUPIED)) {

            entity.setBed(dto.getBed());

            bed.setStatus(BedStatus.OCCUPIED);

        }

        entity.setPatient(dto.getPatient());

        // get the current system time
        entity.setAdmission_date(LocalDateTime.now());

        assert bed != null;
        if (bed.getStatus() == BedStatus.OCCUPIED) {
            entity.setAdmission_status(AdmissionStatus.ADMISSION);
        } else if (bed.getStatus() == BedStatus.IN_PREPARATION) {
            entity.setAdmission_status(AdmissionStatus.DISCHARGE);
        }
    }

}
