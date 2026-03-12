package com.Bus.Bus_Booking_System.entity;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String agencyName;

    @Column(name = "route_from", updatable = false)
    private String routeFrom;

    @Column(name = "route_to", updatable = false)
    private String routeTo;

    @Column(updatable = false)
    private String distance;

    @Column(updatable = false)
    private String duration;

    private String departure;

    private String arrival;

    private String busType;

    @OneToMany(mappedBy = "bus", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Booking> bookings = new ArrayList<>();
}