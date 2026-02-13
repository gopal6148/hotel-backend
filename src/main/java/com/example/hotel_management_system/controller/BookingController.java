package com.example.hotel_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotel_management_system.dto.DashboardDTO;
import com.example.hotel_management_system.entity.Booking;
import com.example.hotel_management_system.service.BookingService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/bookings")
public class BookingController {
	@Autowired
    private BookingService bookingService;
	

    @PostMapping
    public Booking save(@RequestBody Booking booking) {
        return bookingService.saveBooking(booking);
    }

    @GetMapping
    public List<Booking> list() {
        return bookingService.getAll();
    }
    
    @GetMapping("/dashboard-stats")
    public DashboardDTO getDashboardStats() {
        return bookingService.getDashboardStats();
    }

    @PutMapping("/{id}/allocate-room")
    public Booking allocateRoom(@PathVariable Long id, @RequestParam String roomNo) {
        return bookingService.allocateRoom(id, roomNo);
    }

    @PutMapping("/{id}/check-in")
    public Booking checkIn(@PathVariable Long id) {
        return bookingService.updateStatus(id, "CHECK-IN");
    }

    @PutMapping("/{id}/check-out")
    public Booking checkOut(@PathVariable Long id) {
        return bookingService.updateStatus(id, "CHECK-OUT");
    }

}
