package com.Bus.Bus_Booking_System.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AllDto {

	private BookingDto bdt;
	private CustomerDto cdt;
	private BusDto budt;
	
}
