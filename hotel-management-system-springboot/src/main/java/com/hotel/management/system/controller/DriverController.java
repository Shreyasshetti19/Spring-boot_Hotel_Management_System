package com.hotel.management.system.controller;

import com.hotel.management.system.entity.Driver;
import com.hotel.management.system.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/drivers")
public class DriverController {

    @Autowired
    private DriverService driverService;

    @GetMapping
    public String viewDrivers(Model model) {
        List<Driver> drivers = driverService.getAllDrivers();
        model.addAttribute("drivers", drivers);
        return "view-drivers";
    }

    @GetMapping("/add")
    public String addDriverForm(Model model) {
        model.addAttribute("driver", new Driver());
        return "add-driver";
    }

    @PostMapping("/add")
    public String addDriver(@ModelAttribute("driver") Driver driver) {
        driverService.addDriver(driver);
        return "redirect:/drivers";
    }
}
