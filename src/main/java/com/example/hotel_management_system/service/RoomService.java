package com.example.hotel_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hotel_management_system.entity.Rooms;
import com.example.hotel_management_system.repositry.RoomRepo;

@Service
public class RoomService {
	@Autowired
	private RoomRepo roomRepo;
	
	public Rooms saveRoom(Rooms room) {
		return roomRepo.save(room);
	}

	public List<Rooms> getAllRoom() {
		return roomRepo.findAll();
	}

}
