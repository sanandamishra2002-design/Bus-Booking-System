package com.Bus.Bus_Booking_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Bus.Bus_Booking_System.entity.Bus;

@Repository
public interface BusRepository extends JpaRepository<Bus, Integer> {

}
