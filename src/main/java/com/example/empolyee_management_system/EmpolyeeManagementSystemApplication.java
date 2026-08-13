package com.example.empolyee_management_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class EmpolyeeManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmpolyeeManagementSystemApplication.class, args);
	}
	@Bean
	PasswordEncoder passwordEncoder () {
		return new BCryptPasswordEncoder();
		
	}

}
