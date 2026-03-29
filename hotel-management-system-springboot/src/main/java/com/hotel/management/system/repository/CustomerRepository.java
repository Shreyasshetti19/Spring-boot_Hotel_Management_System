package com.hotel.management.system.repository;

import com.hotel.management.system.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findTop5ByOrderByCheckInDateDesc();

    @Query("SELECT COALESCE(SUM(c.deposit), 0.0) FROM Customer c")
    Double getTotalRevenue();

    Long countByCheckInStatus(String checkInStatus);
}
