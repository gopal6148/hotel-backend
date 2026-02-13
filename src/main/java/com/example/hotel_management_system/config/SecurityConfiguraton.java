package com.example.hotel_management_system.config;


import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.example.hotel_management_system.service.UserService;


@Configuration
@EnableWebSecurity
public class SecurityConfiguraton {
	 @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

	        http
	          .csrf().disable()
	          .authorizeHttpRequests(auth -> auth
	              .requestMatchers(
	                  "/login.html",
	                  "/css/**",
	                  "/js/**",
	                  "/images/**"
	              ).permitAll()
	              .requestMatchers("/expense/**", "/api/bookings/**",
	            		  "/hotel/**", "/api/report/**", "/room/**").permitAll()
	              .anyRequest().authenticated()
	          )
	          .formLogin(form -> form
	              .loginPage("/login.html")
	              .loginProcessingUrl("/login")
	              .defaultSuccessUrl("/index.html", true)
	              .failureUrl("/login.html?error=true")
	              .permitAll()
	          )
	          .logout(logout -> logout
	              .logoutUrl("/logout")
	              .logoutSuccessUrl("/login.html")
	          );

	        return http.build();
	    }
	
    @Bean
	public UserDetailsService userDetailService() {
		return new UserService();
	}
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	@Bean
	public AuthenticationManager authenticationManger(UserDetailsService userDetailsService,
			PasswordEncoder passwordEncoder) {
		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
		daoAuthenticationProvider.setUserDetailsService(userDetailsService);
		daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);
		return new ProviderManager(daoAuthenticationProvider);
	}
	
	@Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.setAllowedOrigins(List.of("http://127.0.0.1:5500", "http://localhost:5500")); // Add localhost just in case
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
	

}
