package com.hotel.management.system.repository;

import com.hotel.management.system.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, String> {
    List<Room> findByAvailability(String availability);

    Long countByType(String type);
    Long countByTypeAndAvailability(String type, String availability);
}
