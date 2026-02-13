package com.example.hotel_management_system.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotel_management_system.entity.Expense;
import com.example.hotel_management_system.service.ExpenseService;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/expense")
public class ExpenseController {
	@Autowired
	private ExpenseService ex;
	
	@GetMapping
	public List<Expense> getAll() {
		return ex.getAll();
	}
	
	@PostMapping
	public Expense expenseSave(@RequestBody Expense expense) {
		return ex.expenseSave(expense);
	}
	
	@GetMapping("/list")
	public List<Map<String, Object>> list(){
		return ex.list();
	}

}
