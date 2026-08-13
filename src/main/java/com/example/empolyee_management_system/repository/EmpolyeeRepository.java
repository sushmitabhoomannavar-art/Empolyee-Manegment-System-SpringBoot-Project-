package com.example.empolyee_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.empolyee_management_system.entity.Empolyee;

public interface EmpolyeeRepository extends JpaRepository<Empolyee, String> {

}
