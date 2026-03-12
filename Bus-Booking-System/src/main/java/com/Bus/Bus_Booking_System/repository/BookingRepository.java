package com.Bus.Bus_Booking_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Bus.Bus_Booking_System.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, String> {

}
