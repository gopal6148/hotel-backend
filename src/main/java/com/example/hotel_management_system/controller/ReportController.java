package com.example.hotel_management_system.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotel_management_system.entity.Booking;
import com.example.hotel_management_system.entity.Expense;
import com.example.hotel_management_system.repositry.BookingRepository;
import com.example.hotel_management_system.repositry.ExpenseRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/report")
public class ReportController {
	@Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private ExpenseRepository expenseRepo;
    
 // Example Endpoint: http://localhost:8080/api/report/data?startDate=2026-02-01&endDate=2026-02-28
    @GetMapping("/data")
    public ReportData getReportData(
            @RequestParam String startDate,
            @RequestParam String endDate) {

        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);

        // You need to add these methods in your Repository interfaces
        List<Booking> bookings = bookingRepo.findByFromDateBetween(start, end);
        List<Expense> expenses = expenseRepo.findByExpenseDateBetween(start, end);

        return new ReportData(bookings, expenses);
    }
    
 // Simple DTO class
    static class ReportData {
        private List<Booking> bookings;
        private List<Expense> expenses;
        
        public ReportData(List<Booking> b, List<Expense> e) {
            this.bookings = b;
            this.expenses = e;
        }

        // Add these Getters
        public List<Booking> getBookings() { return bookings; }
        public List<Expense> getExpenses() { return expenses; }
    }

}
