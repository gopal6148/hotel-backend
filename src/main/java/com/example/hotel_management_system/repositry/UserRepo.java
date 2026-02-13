package com.example.hotel_management_system.repositry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hotel_management_system.entity.UserLogin;

public interface UserRepo extends JpaRepository<UserLogin, Long>{
	public Optional<UserLogin> findByUsername(String username);

}
