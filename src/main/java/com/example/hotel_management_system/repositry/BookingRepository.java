package com.example.hotel_management_system.repositry;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.hotel_management_system.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long>{
	
	@Query("select count(b) from Booking b where b.fromDate = :date")
    long todayBookings(@Param("date") LocalDate date);
	
	// --- ADD THIS REQUIRED LINE ---
    long countByStatus(String status);
    
    List<Booking> findByFromDateBetween(LocalDate start, LocalDate end);

}
