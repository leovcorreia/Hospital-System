package com.hospital.hospital.repositories;

import com.hospital.hospital.entities.Hospital;
import com.hospital.hospital.entities.Ward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HospitalRepository extends JpaRepository<Hospital, Long> {
}
