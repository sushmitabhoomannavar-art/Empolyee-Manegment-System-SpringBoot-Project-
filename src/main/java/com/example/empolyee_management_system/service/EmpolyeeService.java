package com.example.empolyee_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.empolyee_management_system.entity.Empolyee;
import com.example.empolyee_management_system.repository.EmpolyeeRepository;

@Service
public class EmpolyeeService {
	private EmpolyeeRepository empolyeeRepository;
	public EmpolyeeService(EmpolyeeRepository empolyeeRepository) {
		this.empolyeeRepository = empolyeeRepository;
	}
	public String createEmpolyee(Empolyee empolyee) {
		empolyeeRepository.save(empolyee);
		return "empolyee data inserted";
	}
	public Empolyee fetchEmpolyeeById(String email) {
		return empolyeeRepository.findById(email).get();
		}
	public List<Empolyee> fetchAllEmpolyee(){
		return empolyeeRepository.findAll();		
	}
public String deleteEmployeeById(String email) {
	empolyeeRepository.deleteById(email);
	return "empolyee data deleted";
}
public String updateEmpolyeeById(String email, Empolyee empolyee) {
	Empolyee ExistingEmpolyee = empolyeeRepository.findById(email).get();
	ExistingEmpolyee.setName(empolyee.getName());
	ExistingEmpolyee.setSalary(empolyee.getSalary());
	ExistingEmpolyee.setDepartment(empolyee.getDepartment());
	empolyeeRepository.save(ExistingEmpolyee);
	return "Empolyee Data Updated Successfully";
}

	
	
}


