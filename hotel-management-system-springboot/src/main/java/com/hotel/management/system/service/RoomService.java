package com.hotel.management.system.service;

import com.hotel.management.system.entity.Room;
import com.hotel.management.system.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public List<Room> getAvailableRooms() {
        return roomRepository.findByAvailability("Available");
    }

    public Room addRoom(Room room) {
        return roomRepository.save(room);
    }

    public Room getRoomByNumber(String roomNumber) {
        return roomRepository.findById(roomNumber).orElse(null);
    }

    public void deleteRoom(String roomNumber) {
        roomRepository.deleteById(roomNumber);
    }
}
