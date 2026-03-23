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
import com.hospital.hospital.repositories.*;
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

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private BedRepository bedRepository;

    @Autowired
    private RoomService roomService;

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

        Bed bed = bedRepository.findById(dto.getBedId())
                .orElseThrow(() -> new ResourceNotFoundException("Bed not found (ID: " + dto.getBedId()+ ")"));

        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found (ID: " + dto.getPatientId()+ ")"));

        entity.setBed(bed);
        entity.setPatient(patient);
        entity.setAdmission_date(LocalDateTime.now());

        // ADMISSION
        if (code == 1) {

            // don´t allow hospitalization if patient is already admitted
            if (admissionLogRepository.isPatientCurrentlyAdmitted(patient.getId())) {
                throw new IllegalArgumentException("Patient is already admitted");
            }

            if (bed.getStatus() != BedStatus.UNOCCUPIED) {
                throw new IllegalArgumentException("Bed is not available for admission");
            }

            bed.setStatus(BedStatus.OCCUPIED);
            roomService.updateRoomStatus(bed.getRoom());

            entity.setAdmission_status(AdmissionStatus.ADMISSION);
        }

        // DISCHARGE (after it would be better to search for the last active admission in the bed, and not trust the patientId for discharges)
        else if (code == 2) {

            if (bed.getStatus() != BedStatus.OCCUPIED) {
                throw new IllegalArgumentException("Cannot discharge: bed is not occupied");
            }

            bed.setStatus(BedStatus.IN_PREPARATION);
            roomService.updateRoomStatus(bed.getRoom());

            entity.setAdmission_status(AdmissionStatus.DISCHARGE);
        }
    }

}
