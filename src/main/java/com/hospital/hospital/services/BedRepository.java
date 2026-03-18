package com.hospital.hospital.services;

import com.hospital.hospital.entities.Bed;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BedRepository extends JpaRepository<Bed, Long> {
}