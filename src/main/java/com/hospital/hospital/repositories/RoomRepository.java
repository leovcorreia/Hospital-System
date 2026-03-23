package com.hospital.hospital.repositories;

import com.hospital.hospital.entities.Bed;
import com.hospital.hospital.entities.Room;
import com.hospital.hospital.projections.RoomQuantityBySpecialtyProjection;
import com.hospital.hospital.projections.RoomsWithBedAvailableProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    // Uses projection as the return
    @Query(nativeQuery = true, value = "SELECT " +
            "    SUM(CASE WHEN r.status = 'AVAILABLE' THEN 1 ELSE 0 END) AS roomsAvailable, " +
            "    SUM(CASE WHEN r.status = 'UNAVAILABLE' THEN 1 ELSE 0 END) AS roomsUnavailable, " +
            "    COUNT(*) AS roomTotalQuantity, " +
            "    w.specialty AS specialty " +
            "FROM rooms r " +
            "INNER JOIN wards w ON r.ward_id = w.id " +
            "WHERE UPPER(w.specialty) = UPPER(:specialty) " +
            "GROUP BY w.specialty ")
    RoomQuantityBySpecialtyProjection roomQuantityBySpecialty(String specialty);

    @Query(nativeQuery = true, value = "SELECT r.room_code AS roomCode, r.id AS roomId, COUNT(b.status = 'UNOCCUPIED') AS bedsAvailable " +
            "FROM beds b " +
            "INNER JOIN rooms r ON r.id = b.room_id " +
            "WHERE b.status = 'UNOCCUPIED' " +
            "GROUP BY r.room_code, r.id ")
    List<RoomsWithBedAvailableProjection> roomsWithBedAvailable();

}
