package com.Bus.Bus_Booking_System.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingDto {
    
    private String id;
    
    private BusDto bus;

    private CustomerDto customer;

    private Integer seatNumber;
    
    private LocalDateTime bookingTime;

	public BookingDto(BusDto bus, CustomerDto customer, Integer seatNumber) {
		super();
		this.bus = bus;
		this.customer = customer;
		this.seatNumber = seatNumber;
		this.bookingTime = LocalDateTime.now();
		id = customer.getId()+"-"+bus.getId();	
	}
    
    
    
    
    
    
}
