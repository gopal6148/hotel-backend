package com.example.hotel_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotel_management_system.entity.Rooms;
import com.example.hotel_management_system.service.RoomService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/room")
public class RoomController {
	
	@Autowired
	private RoomService roomService;
	
	@PostMapping
	public Rooms saveRoom(@RequestBody Rooms room) {
		return roomService.saveRoom(room);
	}
	
	@GetMapping
	public List<Rooms> getAllRoom() {
		return roomService.getAllRoom();
	}

}
