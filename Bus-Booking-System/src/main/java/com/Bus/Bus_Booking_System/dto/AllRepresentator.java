package com.Bus.Bus_Booking_System.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AllRepresentator {

	private String customerId;
	private String customerName;
	private String customerPhoneNumber;
	
	private String bookingId;
	private Integer seatNumber;
	private LocalDateTime bookingTime;
	
	private Integer busId;
	private String busAgencyName;
	private String busRouteFrom;
    private String busRouteTo;
    private String busDistance;
    private String busDuration;
    private String busDeparture;
    private String busArrival;
    private String busType;
	
	
}
