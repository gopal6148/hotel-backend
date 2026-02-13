package com.example.hotel_management_system.repositry;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hotel_management_system.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long>{
	List<Expense> findByExpenseDateBetween(LocalDate start, LocalDate end);

}
