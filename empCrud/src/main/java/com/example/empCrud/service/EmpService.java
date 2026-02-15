package com.example.empCrud.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.empCrud.entity.Employee;
import com.example.empCrud.repo.EmpRepository;

@Service
public class EmpService {

	private EmpRepository repo;

	public EmpService(EmpRepository empRepo) {
		repo = empRepo;
	}

	public Employee saveEmp(Employee emp) {
		emp.setRole("EMP"); // default role
		return repo.save(emp);
	}

	// fetch all
	public List<Employee> getAllEmp() {
		return repo.findAll();
	}

	public Optional<Employee> getEmp(String email) {
		return repo.findById(email);
	}
	
	public Employee login(String email , String pass) {
		Optional<Employee> empOpt = repo.findByEmailAndPass(email, pass) ;
		if(empOpt.isPresent()) {
			return empOpt.get() ;
		}else {
			return null ;
		}
	}
	
	public void deleteEmp(String email) {
		repo.deleteById(email);
	}
	
	public Map<String, Long> getStats() {
        Map<String, Long> stats = new HashMap<>();

        stats.put("total", repo.count());
        stats.put("empCount", repo.countByRole("EMP"));
        stats.put("adminCount", repo.countByRole("ADMIN"));

        return stats;
    }

}
