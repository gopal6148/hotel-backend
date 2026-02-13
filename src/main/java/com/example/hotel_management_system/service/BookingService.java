package com.example.hotel_management_system.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hotel_management_system.dto.DashboardDTO;
import com.example.hotel_management_system.entity.Booking;
import com.example.hotel_management_system.repositry.BookingRepository;

@Service
public class BookingService {
	 @Autowired
	    private BookingRepository bookingRepository;
	 
	 public Booking saveBooking(Booking booking) {
	        booking.setStatus("BOOKED");
	        return bookingRepository.save(booking);
	    }

	    public List<Booking> getAll() {
	        return bookingRepository.findAll();
	    }
	    
	    public DashboardDTO getDashboardStats() {
	        DashboardDTO stats = new DashboardDTO();
	        stats.setTotalHotels(1);
	        stats.setTotalRooms(20);
	        stats.setTodayBookings(bookingRepository.todayBookings(LocalDate.now()));
	        stats.setCheckedInCount(bookingRepository.countByStatus("CHECK-IN"));
	        return stats;
	    }

	    public Booking allocateRoom(Long id, String roomNo) {
	        Booking booking = bookingRepository.findById(id).orElseThrow();
	        booking.setRoomNo(roomNo);
	        if ("BOOKED".equals(booking.getStatus())) {
	            booking.setStatus("ALLOCATED");
	        }
	        return bookingRepository.save(booking);
	    }

	    public Booking updateStatus(Long id, String newStatus) {
	        Booking booking = bookingRepository.findById(id).orElseThrow();
	        booking.setStatus(newStatus);
	        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
	        
	        if ("CHECK-IN".equals(newStatus)) booking.setCheckInTime(now);
	        if ("CHECK-OUT".equals(newStatus)) booking.setCheckOutTime(now);
	        
	        return bookingRepository.save(booking);
	    }

}
