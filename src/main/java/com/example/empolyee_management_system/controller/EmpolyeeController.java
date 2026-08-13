package com.example.empolyee_management_system.controller;

import java.util.List;


import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.empolyee_management_system.entity.Empolyee;
import com.example.empolyee_management_system.service.EmpolyeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/empolyees")
public class EmpolyeeController {
	private EmpolyeeService employeeService;

	public EmpolyeeController(EmpolyeeService empolyeeService) {
		this.employeeService = empolyeeService;
	}
	@PostMapping
	public String createEmpolyee(@RequestBody Empolyee empolyee) {
		return employeeService.createEmpolyee(empolyee);
	}
		
		
		@GetMapping("/{email}")
	    public Empolyee fetchEmployeeById(@PathVariable String email) {
			return employeeService .fetchEmpolyeeById(email);
			
		}
	
	@GetMapping
	public List<Empolyee> fetchAllEmpolyee(){
		return employeeService.fetchAllEmpolyee();
		
	}
	@DeleteMapping("/{email}")
	public String deleteEmpolyeeById(@PathVariable String email) {
		employeeService.deleteEmployeeById(email);
		return "empolyee data deleted";
	}
	@PutMapping("/{email}")
	public String updateEmpolyeeById( @PathVariable String email,@Valid @RequestBody Empolyee empolyee) {
		return employeeService.updateEmpolyeeById(email,empolyee);
		

	}
	}


	


