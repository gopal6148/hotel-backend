package com.example.hotel_management_system.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hotel_management_system.entity.Hotel;

public interface HotelRepo extends JpaRepository<Hotel, Long>{

}
