package com.hotel.management.system.controller;

import com.hotel.management.system.entity.User;
import com.hotel.management.system.service.UserService;
import com.hotel.management.system.repository.CustomerRepository;
import com.hotel.management.system.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class DashboardController {

    @Autowired
    private UserService userService;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private RoomRepository roomRepository;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") User user) {
        userService.registerUser(user);
        return "redirect:/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("recentCustomers", customerRepository.findTop5ByOrderByCheckInDateDesc());
        model.addAttribute("totalRevenue", customerRepository.getTotalRevenue());
        model.addAttribute("pendingCount", customerRepository.countByCheckInStatus("Checked In"));
        model.addAttribute("completedCount", customerRepository.countByCheckInStatus("Checked Out"));
        
        long totalCustomers = customerRepository.count();
        model.addAttribute("newCustomers", totalCustomers);

        long singleBedsTotal = roomRepository.countByType("Single Bed");
        long singleBedsOccupied = roomRepository.countByTypeAndAvailability("Single Bed", "Occupied");
        int singleBedGauge = singleBedsTotal == 0 ? 0 : (int)((double)singleBedsOccupied / singleBedsTotal * 100);
        
        long doubleBedsTotal = roomRepository.countByType("Double Bed");
        long doubleBedsOccupied = roomRepository.countByTypeAndAvailability("Double Bed", "Occupied");
        int doubleBedGauge = doubleBedsTotal == 0 ? 0 : (int)((double)doubleBedsOccupied / doubleBedsTotal * 100);
        
        model.addAttribute("singleBedsTotal", singleBedsTotal);
        model.addAttribute("singleBedGauge", singleBedGauge);
        model.addAttribute("doubleBedsTotal", doubleBedsTotal);
        model.addAttribute("doubleBedGauge", doubleBedGauge);

        return "dashboard";
    }

    @GetMapping("/")
    public String home() {
        return "login";
    }
}
