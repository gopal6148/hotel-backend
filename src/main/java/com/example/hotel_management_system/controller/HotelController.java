package com.example.hotel_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotel_management_system.entity.Hotel;
import com.example.hotel_management_system.service.HotelService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/hotel")
public class HotelController {
	
	@Autowired
	private HotelService hotelService;
	
	@PostMapping
	public Hotel saveHote(@RequestBody Hotel hotel) {
		return hotelService.saveHotel(hotel);
	}
	
	@GetMapping
	public List<Hotel> getAllHotel(){
		return hotelService.getAllHotel();
	}

}
