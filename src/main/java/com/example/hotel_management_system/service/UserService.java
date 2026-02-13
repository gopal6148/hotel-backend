package com.example.hotel_management_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.hotel_management_system.entity.UserLogin;
import com.example.hotel_management_system.repositry.UserRepo;


@Service
@Primary
public class UserService implements UserDetailsService{
	
	@Autowired
	private UserRepo userRepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		UserLogin user = userRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
		return User.builder()
                .username(user.getUsername()) // Fix typo in your getter if needed
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
	}
	

}
