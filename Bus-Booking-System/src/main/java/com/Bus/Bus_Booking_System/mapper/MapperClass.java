package com.Bus.Bus_Booking_System.mapper;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.Bus.Bus_Booking_System.dto.AdminDto;
import com.Bus.Bus_Booking_System.dto.AllRepresentator;
import com.Bus.Bus_Booking_System.dto.BookingDto;
import com.Bus.Bus_Booking_System.dto.BusDto;
import com.Bus.Bus_Booking_System.dto.CustomerDto;
import com.Bus.Bus_Booking_System.entity.Admin;
import com.Bus.Bus_Booking_System.entity.Booking;
import com.Bus.Bus_Booking_System.entity.Bus;
import com.Bus.Bus_Booking_System.entity.Customer;

@Component
public class MapperClass {

    public BusDto toBusDto(Bus bus) {
        if (bus == null) return null;
        BusDto dto = new BusDto();
        dto.setId(bus.getId());
        dto.setAgencyName(bus.getAgencyName());
        dto.setArrival(bus.getArrival());
        dto.setRouteFrom(bus.getRouteFrom());
        dto.setRouteTo(bus.getRouteTo());
        dto.setDistance(bus.getDistance());
        dto.setDuration(bus.getDuration());
        dto.setBusType(bus.getBusType());
        dto.setDeparture(bus.getDeparture());
        return dto;
    }

    public Bus toBus(BusDto busDto) {
        if (busDto == null) return null;
        Bus bus = new Bus();
        bus.setId(busDto.getId());
        bus.setAgencyName(busDto.getAgencyName());
        bus.setArrival(busDto.getArrival());
        bus.setRouteFrom(busDto.getRouteFrom());
        bus.setRouteTo(busDto.getRouteTo());
        bus.setDistance(busDto.getDistance());
        bus.setDuration(busDto.getDuration());
        bus.setBusType(busDto.getBusType());
        bus.setDeparture(busDto.getDeparture());
        return bus;
    }

    public Booking toBooking(BookingDto bdt) {
        if (bdt == null) return null;
        Booking b = new Booking();
        b.setBookingTime(LocalDateTime.now());
        b.setSeatNumber(bdt.getSeatNumber());
        
        if (bdt.getBus() != null) {
            b.setBus(toBus(bdt.getBus()));
        }
        
        if (bdt.getCustomer() != null) {
            Customer customer = new Customer();
            String name = bdt.getCustomer().getName();
            String phone = bdt.getCustomer().getPhoneNumber();
            String custId = (name != null && name.length() >= 2 ? name.substring(0, 2) : "XX") + phone;
            
            customer.setId(custId);
            customer.setName(name);
            customer.setPhoneNumber(phone);
            b.setCustomer(customer);
            
            if (bdt.getBus() != null && bdt.getBus().getId() != null) {
                b.setId(custId + "-" + bdt.getBus().getId());
            }
        }
        return b;
    }

    public BookingDto toBookingDto(Booking b) {
        if (b == null) return null;
        BookingDto dto = new BookingDto();
        dto.setId(b.getId());
        dto.setBookingTime(b.getBookingTime());
        dto.setSeatNumber(b.getSeatNumber());
        dto.setBus(toBusDto(b.getBus()));
        dto.setCustomer(toCustomerDto(b.getCustomer()));
        return dto;
    }

    public CustomerDto toCustomerDto(Customer c) {
        if (c == null) return null;
        CustomerDto dto = new CustomerDto();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setPhoneNumber(c.getPhoneNumber());
        return dto;
    }

    public Customer toCustomer(CustomerDto dto) {
        if (dto == null) return null;
        Customer c = new Customer();
        String name = dto.getName();
        String phone = dto.getPhoneNumber();
        String id = (name != null && name.length() >= 2 ? name.substring(0, 2) : "XX") + phone;
        
        c.setId(id);
        c.setName(name);
        c.setPhoneNumber(phone);
        return c;
    }
    
    public List<AllRepresentator> all (List<Booking> bookings){
    	List<AllRepresentator> allRepresentators = new LinkedList<AllRepresentator>();
    	for (Booking b :bookings) allRepresentators.add(getSingleUnit(b));
    	return allRepresentators;
    	
    }
    
    public AllRepresentator getSingleUnit (Booking b) {
    	
    	AllRepresentator a= new AllRepresentator();
		
		a.setCustomerId(b.getCustomer().getId());
		a.setCustomerName(b.getCustomer().getName());
		a.setCustomerPhoneNumber(b.getCustomer().getPhoneNumber());
		
		a.setBookingId(b.getId());
		a.setSeatNumber(b.getSeatNumber());
		a.setBookingTime(b.getBookingTime());
		
		a.setBusId(b.getBus().getId());
		a.setBusAgencyName(b.getBus().getAgencyName());
		a.setBusRouteFrom(b.getBus().getRouteFrom());
		a.setBusRouteTo(b.getBus().getRouteTo());
		a.setBusDistance(b.getBus().getDistance());
		a.setBusDuration(b.getBus().getDuration());
		a.setBusDeparture(b.getBus().getDeparture());
		a.setBusArrival(b.getBus().getArrival());
		a.setBusType(b.getBus().getBusType());
		
		return a;
    	
    }
    
    public AdminDto toAdminDto (Admin a) {
    	AdminDto adt = new AdminDto();
    	adt.setId(a.getId());
    	adt.setUsername(a.getUsername());
    	adt.setPassword(a.getPassword());
    	return adt;
    }
    
    public Admin toAdmin (AdminDto a) {
    	Admin adt = new Admin();
    	adt.setId(a.getId());
    	adt.setUsername(a.getUsername());
    	adt.setPassword(a.getPassword());
    	return adt;
    }
}