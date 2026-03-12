package com.Bus.Bus_Booking_System.service;

import java.util.List;

import org.jspecify.annotations.Nullable;

import com.Bus.Bus_Booking_System.dto.AdminDto;
import com.Bus.Bus_Booking_System.dto.AllDto;
import com.Bus.Bus_Booking_System.dto.AllRepresentator;
import com.Bus.Bus_Booking_System.dto.BookingDto;
import com.Bus.Bus_Booking_System.dto.BusDto;
import com.Bus.Bus_Booking_System.dto.CustomerDto;
import com.Bus.Bus_Booking_System.entity.Booking;
import com.Bus.Bus_Booking_System.entity.Bus;
import com.Bus.Bus_Booking_System.entity.Customer;

public interface ServiceInterface {

	Bus saveBusData (BusDto bdt);
	Booking saveBookingData (BookingDto bdt);
	Customer saveCustomer (CustomerDto cdt);
	void saveAll(AllDto adt);
	List<AllRepresentator> representAll();
	
	AllRepresentator getData(String bookingId);
	
	void updatePersonaleData(String prevName,String prevPhoneNumber,String newName,String newPhoneNumber);
	void deleteData(String bookingId);
	
	void saveAdmin(AdminDto adt);
	List<AdminDto> fetchAdmin();
	void deleteAdmin(AdminDto adt);
	
	List<AllRepresentator> getSingleData(String customerId);
	
}
