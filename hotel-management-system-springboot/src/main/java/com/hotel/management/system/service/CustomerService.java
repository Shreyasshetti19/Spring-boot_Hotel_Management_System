package com.hotel.management.system.service;

import com.hotel.management.system.entity.Customer;
import com.hotel.management.system.entity.Room;
import com.hotel.management.system.repository.CustomerRepository;
import com.hotel.management.system.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private RoomRepository roomRepository;

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }

    @Transactional
    public Customer addCustomer(Customer customer) {
        // Fetch the full Room entity to avoid nullifying mandatory fields like price, type, status
        if (customer.getRoom() != null && customer.getRoom().getRoomNumber() != null) {
            Room room = roomRepository.findById(customer.getRoom().getRoomNumber()).orElse(null);
            if (room != null) {
                room.setAvailability("Occupied");
                roomRepository.save(room);
                customer.setRoom(room); // Set the managed room back to customer
            }
        }
        if (customer.getCheckInDate() == null) {
            customer.setCheckInDate(LocalDateTime.now());
        }
        return customerRepository.save(customer);
    }

    @Transactional
    public void checkOutCustomer(Long customerId) {
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer != null) {
            Room room = customer.getRoom();
            if (room != null) {
                room.setAvailability("Available");
                roomRepository.save(room);
            }
            customerRepository.delete(customer);
        }
    }
}
