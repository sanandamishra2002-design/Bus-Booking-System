package com.Bus.Bus_Booking_System.service.implemented;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Bus.Bus_Booking_System.dto.AdminDto;
import com.Bus.Bus_Booking_System.dto.AllDto;
import com.Bus.Bus_Booking_System.dto.AllRepresentator;
import com.Bus.Bus_Booking_System.dto.BookingDto;
import com.Bus.Bus_Booking_System.dto.BusDto;
import com.Bus.Bus_Booking_System.dto.CustomerDto;
import com.Bus.Bus_Booking_System.entity.Admin;
import com.Bus.Bus_Booking_System.entity.Booking;
import com.Bus.Bus_Booking_System.entity.Bus;
import com.Bus.Bus_Booking_System.entity.Customer;
import com.Bus.Bus_Booking_System.mapper.MapperClass;
import com.Bus.Bus_Booking_System.repository.AdminRepository;
import com.Bus.Bus_Booking_System.repository.BookingRepository;
import com.Bus.Bus_Booking_System.repository.BusRepository;
import com.Bus.Bus_Booking_System.repository.CustomerRepository;
import com.Bus.Bus_Booking_System.service.ServiceInterface;

import jakarta.transaction.Transactional;


@Service
public class ImplementedService implements ServiceInterface {

	@Autowired
	BookingRepository brps;
	
	@Autowired
	BusRepository busrps;
	
	@Autowired
	CustomerRepository crps;
	
	@Autowired
	AdminRepository art;
	
	@Autowired
	MapperClass mc;
	
	@Override
	public  Bus saveBusData(BusDto bdt) {
		return busrps.save(mc.toBus(bdt));
	}
	@Override
	public Booking saveBookingData(BookingDto bdt) {
		return brps.save(mc.toBooking(bdt));
		}
	@Override
	public Customer saveCustomer(CustomerDto cdt) {
		return crps.save(mc.toCustomer(cdt));
		}
	
	
	@Transactional
	@Override
	public void saveAll(AllDto adt) {
		Bus bdt=  saveBusData(adt.getBudt());
		Customer cdt =saveCustomer(adt.getCdt());
		Booking bodt = mc.toBooking(adt.getBdt());
		bodt.setCustomer(cdt);
		bodt.setBus(bdt);
		bodt.setId(cdt.getId() + "-" + bdt.getId());
		brps.save(bodt);
	}
	
	@Override
	public List<AllRepresentator> representAll() {
		return mc.all(brps.findAll());
	}
	
	@Override
	public AllRepresentator getData(String bookingId) {
		Optional<Booking> bk = brps.findById(bookingId);
		if (bk.isPresent())return mc.getSingleUnit(bk.get());
		else return null;
	}
	
	@Override
	@Transactional
	public void updatePersonaleData(String prevName, String prevPhoneNumber, String newName, String newPhoneNumber) {
		List<Booking> bookings = brps.findAll();
		Booking bdt = null;
		for (Booking booking:bookings) if (prevName.equals(booking.getCustomer().getName())&&prevPhoneNumber.equals(booking.getCustomer().getPhoneNumber()))bdt = booking;
		bdt.getCustomer().setName(newName);
		bdt.getCustomer().setPhoneNumber(newPhoneNumber);
		
		if (bdt!=null)brps.save(bdt);
		
		
	}
	
	@Override
	public void deleteData(String bookingId) {
		if (brps.existsById(bookingId)) brps.deleteById(bookingId);
		else System.out.println("Booking Id Not Found : "+bookingId);
	}
	
	@Override
	public void saveAdmin(AdminDto adt) {
		art.save(mc.toAdmin(adt));
	}
	
	@Override
	public List<AdminDto> fetchAdmin() {
		List<AdminDto> adt = new ArrayList<AdminDto>();
		List<Admin> ad = art.findAll();
		for (Admin as :ad) adt.add(mc.toAdminDto(as));
		return adt;
	}
	
	@Transactional
	@Override
	public void deleteAdmin(AdminDto adt) {
		List<Admin> ad = art.findAll();
		Admin admin = null;
		for (Admin a : ad) if (a.getUsername().equalsIgnoreCase(adt.getUsername())&&a.getPassword().equalsIgnoreCase(adt.getPassword()))admin = a;
		if (admin!=null) art.delete(admin);	
	}
	@Override
	public List<AllRepresentator> getSingleData(String customerId) {
		Optional <Customer> cop = crps.findById(customerId);
		Customer c = null;
		if (cop.isPresent()) c = cop.get();
		else return null;
		List<AllRepresentator> alrp = new ArrayList<AllRepresentator>();
		for (Booking b :c.getBookings()) alrp.add(mc.getSingleUnit(b));
		return alrp;
	}
	
	
	
	
	

	

	
}
