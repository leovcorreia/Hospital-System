package com.hospital.hospital.repositories;

import com.hospital.hospital.entities.Bed;
import com.hospital.hospital.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
}
