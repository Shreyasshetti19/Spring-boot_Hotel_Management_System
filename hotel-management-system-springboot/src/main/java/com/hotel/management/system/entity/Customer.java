package com.hotel.management.system.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_type", nullable = false)
    private String idType; // Passport, Aadhar Card, etc.

    @Column(name = "id_number", nullable = false)
    private String idNumber;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String gender;

    @Column(nullable = false)
    private String country;

    @ManyToOne
    @JoinColumn(name = "room_number", referencedColumnName = "room_number")
    private Room room;

    @Column(name = "check_in_status", nullable = false)
    private String checkInStatus;

    @Column(nullable = false)
    private Double deposit;

    @Column(name = "check_in_date")
    private LocalDateTime checkInDate;
}
