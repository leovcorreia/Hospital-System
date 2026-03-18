package com.hospital.hospital.repositories;

import com.hospital.hospital.entities.Room;
import com.hospital.hospital.entities.Ward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WardRepository extends JpaRepository<Ward, Long> {
}
