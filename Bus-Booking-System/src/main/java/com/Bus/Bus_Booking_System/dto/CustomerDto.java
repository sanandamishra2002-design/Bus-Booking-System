package com.Bus.Bus_Booking_System.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDto {
    
    private String id;
    
    private String name;
    
    private String phoneNumber;
    
    private List<BookingDto> bookings ;
    
	public CustomerDto( String name, String phoneNumber) {
		super();
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.bookings = new ArrayList<BookingDto>();
		this.id = ""+name.charAt(0)+name.charAt(1)+phoneNumber;
		
	}
    
}
