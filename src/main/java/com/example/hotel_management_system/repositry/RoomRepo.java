package com.example.hotel_management_system.repositry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hotel_management_system.entity.Rooms;

public interface RoomRepo extends JpaRepository<Rooms, Long>{
	List<Rooms> findByHotelId(Long hotelId);

}
