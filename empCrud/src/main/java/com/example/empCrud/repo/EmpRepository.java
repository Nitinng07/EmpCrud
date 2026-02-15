package com.example.empCrud.repo;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.empCrud.entity.Employee;

public interface EmpRepository extends JpaRepository<Employee, String> {

	Optional<Employee> findByEmailAndPass(String email , String pass) ;
	
	long countByRole(String role);

//    List<Employee> findTop5ByOrderByCreatedAtDesc();
	
}
