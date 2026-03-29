package com.hotel.management.system.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room {
    @Id
    @Column(name = "room_number", unique = true, nullable = false)
    private String roomNumber;

    @Column(nullable = false)
    private String availability; // Available, Occupied

    @Column(nullable = false)
    private String status; // Cleaned, Dirty

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private String type; // Single Bed, Double Bed
}
