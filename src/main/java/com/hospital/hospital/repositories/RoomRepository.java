package com.hospital.hospital.repositories;

import com.hospital.hospital.entities.Bed;
import com.hospital.hospital.entities.Room;
import com.hospital.hospital.projections.RoomsWithBedAvailableProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    /*
    @Query(nativeQuery = true, value = "")
    roomQuantityBySpecialty(String specialty);


     */

    @Query(nativeQuery = true, value = "SELECT r.room_code AS roomCode, " +
            "COUNT(b.status = 'UNOCCUPIED') AS bedsAvailable " +
            "FROM beds b " +
            "INNER JOIN rooms r ON r.id = b.room_id " +
            "WHERE b.status = 'UNOCCUPIED' " +
            "GROUP BY r.room_code ")
    List<RoomsWithBedAvailableProjection> roomsWithBedAvailable();

}
