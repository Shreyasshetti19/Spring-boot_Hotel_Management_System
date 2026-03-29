package com.hotel.management.system.controller;

import com.hotel.management.system.entity.Room;
import com.hotel.management.system.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/rooms")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @GetMapping
    public String viewRooms(Model model) {
        List<Room> rooms = roomService.getAllRooms();
        model.addAttribute("rooms", rooms);
        return "view-rooms";
    }

    @GetMapping("/add")
    public String addRoomForm(Model model) {
        model.addAttribute("room", new Room());
        return "add-room";
    }

    @PostMapping("/add")
    public String addRoom(@ModelAttribute("room") Room room) {
        roomService.addRoom(room);
        return "redirect:/rooms";
    }

    @GetMapping("/delete/{roomNumber}")
    public String deleteRoom(@PathVariable String roomNumber) {
        roomService.deleteRoom(roomNumber);
        return "redirect:/rooms";
    }
}
