package com.Bus.Bus_Booking_System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Bus.Bus_Booking_System.dto.AdminDto;
import com.Bus.Bus_Booking_System.dto.AllDto;
import com.Bus.Bus_Booking_System.dto.AllRepresentator;
import com.Bus.Bus_Booking_System.service.ServiceInterface;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/Bus/Directory")
public class Controler {

	@Autowired
	ServiceInterface sifc;
	
	@PostMapping
	public void saveAllDetails (@RequestBody AllDto adt) {
		sifc.saveAll(adt);
	}
	
//	@CrossOrigin(origins = "http://localhost:5173")
	@GetMapping("/solo/data/{customerId}")
	public ResponseEntity<List<AllRepresentator>> representSingleEntity (@PathVariable String customerId){
		return ResponseEntity.ok(sifc.getSingleData(customerId));
	}
	
	@GetMapping
	public ResponseEntity<List<AllRepresentator>> representAll(){
		return ResponseEntity.ok(sifc.representAll());
	}
	
	@GetMapping("/customer/personalData")
	public ResponseEntity<AllRepresentator> representSingleUnit(@RequestParam String bookingId){
		return ResponseEntity.ok(sifc.getData(bookingId));
	}
	
	@PutMapping("/customer/personalData/update")
	public void updatePersonaleData(@RequestParam String prevName,@RequestParam String prevPhoneNumber,@RequestParam String newName,@RequestParam String newPhoneNumber) {
		sifc.updatePersonaleData(prevName,prevPhoneNumber,newName,newPhoneNumber);
	}
	
	@DeleteMapping("/{bookingId}")
	public void deleteDataByAdmin (@PathVariable("bookingId") String bookingId) {
		System.out.println(bookingId);
		sifc.deleteData(bookingId);
	}
	
	@GetMapping("/admin/cred")
	public ResponseEntity<Boolean> authentication(@RequestParam String username , @RequestParam String password) {
//		System.err.println(username +" "+password);
		List<AdminDto> adt = sifc.fetchAdmin();
		for (AdminDto adto :adt) if (adto.getUsername().equalsIgnoreCase(username)&&adto.getPassword().equalsIgnoreCase(password)) return ResponseEntity.ok(true);
		return ResponseEntity.ok(false);
	}
	
	@PostMapping("/admin/cred")
	public void addAdmin (@RequestBody AdminDto adt) {
//		System.err.println(adt.getPassword() +" "+adt.getUsername());
		if (adt.getPassword()!=null && adt.getUsername()!=null)sifc.saveAdmin(adt);
	}
	
	@DeleteMapping("/admin/cred")
	public void deleteAdmin(@RequestBody AdminDto adt) {
//		System.err.println(adt.getPassword() +" "+adt.getUsername());
		sifc.deleteAdmin(adt);
	}
}
