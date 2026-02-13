package com.example.hotel_management_system.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.hotel_management_system.entity.UserLogin;
import com.example.hotel_management_system.repositry.UserRepo;


@Component
public class AdminUserInitilizer {
	@Bean
	public CommandLineRunner createAdminUser(UserRepo userRepo , PasswordEncoder passwordEncoder) {
	return arg -> {
		if(userRepo.findByUsername("admin").isEmpty()) {
			UserLogin user = new UserLogin();
			user.setUsername("admin");
			user.setPassword(passwordEncoder.encode("admin23"));
			user.setRole("ADMIN");
			
			userRepo.save(user);
			System.out.println("Default admin is created");
		}
	};
	}

}
