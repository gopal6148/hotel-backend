package com.example.hotel_management_system.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hotel_management_system.entity.Expense;
import com.example.hotel_management_system.entity.Hotel;
import com.example.hotel_management_system.repositry.ExpenseRepository;
import com.example.hotel_management_system.repositry.HotelRepo;

@Service
public class ExpenseService {
	@Autowired
	private ExpenseRepository expensRepo;
	
	 @Autowired
	    private HotelRepo hotelRepo;
	
	public Expense expenseSave(Expense expens) {
		return expensRepo.save(expens);
	}
	
	public List<Expense> getAll() {
		return expensRepo.findAll();
	}
	
	public List<Map<String, Object>> list(){
		 List<Map<String, Object>> result = new ArrayList<>();

	        for (Expense e : expensRepo.findAll()) {
	            Map<String, Object> row = new HashMap<>();

	            row.put("id", e.getId());
	            row.put("hotelName",
	                    hotelRepo.findById(e.getHotelId())
	                             .map(Hotel::getHotelName)
	                             .orElse("N/A"));
	            row.put("expenseType", e.getExpenseType());
	            row.put("date", e.getExpenseDate());
	            row.put("amount", e.getAmount());
	            row.put("remark", e.getRemark());
	            row.put("createdAt", e.getCreatedAt());
	            
	            result.add(row);
	        }
	        return result;

	}

}
