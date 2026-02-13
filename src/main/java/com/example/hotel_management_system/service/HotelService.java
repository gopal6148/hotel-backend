package com.example.hotel_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hotel_management_system.entity.Hotel;
import com.example.hotel_management_system.repositry.HotelRepo;

@Service
public class HotelService {
	
	@Autowired
	private HotelRepo hotelRepo;
	
	public Hotel saveHotel(Hotel hotel) {
		return hotelRepo.save(hotel);
	}
	
	public List<Hotel> getAllHotel() {
		return hotelRepo.findAll();
	}

}
