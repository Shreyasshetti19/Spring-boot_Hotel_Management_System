package com.hotel.management.system.controller;

import com.hotel.management.system.entity.Customer;
import com.hotel.management.system.entity.Room;
import com.hotel.management.system.service.CustomerService;
import com.hotel.management.system.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Controller
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private RoomService roomService;

    @GetMapping
    public String viewCustomers(Model model) {
        List<Customer> customers = customerService.getAllCustomers();
        model.addAttribute("customers", customers);
        return "view-customers";
    }

    @GetMapping("/add")
    public String addCustomerForm(Model model) {
        List<Room> availableRooms = roomService.getAvailableRooms();
        model.addAttribute("customer", new Customer());
        model.addAttribute("availableRooms", availableRooms);
        return "add-customer";
    }

    @PostMapping("/add")
    public String addCustomer(@ModelAttribute("customer") Customer customer) {
        customerService.addCustomer(customer);
        return "redirect:/customers";
    }

    @GetMapping("/checkout/{id}")
    public String checkout(@PathVariable Long id, Model model) {
        Customer customer = customerService.getCustomerById(id).orElse(null);
        if (customer != null) {
            long days = ChronoUnit.DAYS.between(customer.getCheckInDate(), LocalDateTime.now());
            if (days < 1) days = 1; // Minimum 1 day charge
            
            double totalAmount = days * customer.getRoom().getPrice();
            double pendingAmount = totalAmount - customer.getDeposit();

            model.addAttribute("customer", customer);
            model.addAttribute("days", days);
            model.addAttribute("totalAmount", totalAmount);
            model.addAttribute("pendingAmount", pendingAmount);
            return "payment";
        }
        return "redirect:/customers";
    }

    @PostMapping("/checkout/confirm")
    public String confirmCheckout(@RequestParam Long id) {
        customerService.checkOutCustomer(id);
        return "redirect:/customers";
    }
}
