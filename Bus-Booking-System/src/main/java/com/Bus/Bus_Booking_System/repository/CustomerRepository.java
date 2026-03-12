package com.Bus.Bus_Booking_System.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.Bus.Bus_Booking_System.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, String> {

	
}
