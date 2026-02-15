package com.example.empCrud.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.empCrud.dto.ApiResponse;
import com.example.empCrud.entity.Employee;
import com.example.empCrud.service.EmpService;
import jakarta.servlet.http.HttpSession;

//@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/employees")
public class EmpController {

	@Autowired
	private EmpService service;

	@PostMapping
	public ResponseEntity<ApiResponse> addEmp(@RequestBody Employee emp) {
		if (service.getEmp(emp.getEmail()).isPresent()) {
			return ResponseEntity.badRequest().body(new ApiResponse("EMAIL_EXISTS", null));
		}
		Employee saveEmp = service.saveEmp(emp);
		return ResponseEntity.ok(new ApiResponse("SUCCESS", saveEmp));
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Employee emp) {
		if (emp.getEmail() == null || emp.getPass() == null) {
			return ResponseEntity.badRequest().body(new ApiResponse("MISSING_FIELDS", null));
		}
		Optional<Employee> existing = service.getEmp(emp.getEmail());
		if (existing.isPresent()) {
			Employee dbEmp = existing.get();
			if (dbEmp.getPass().equals(emp.getPass())) {
				dbEmp.setPass(null); // 🔒 hide password
				return ResponseEntity.ok(new ApiResponse("SUCCESS", dbEmp)); // ✅ JSON employee
			}
		}
		return ResponseEntity.status(401).body(new ApiResponse("INVALID", null));
	}

	@PostMapping("/logout")
	public ResponseEntity<?> logout(HttpSession session) {
		session.invalidate();
		return ResponseEntity.ok("Logged out");
	}

	@GetMapping("/getAll")
	public ResponseEntity<?> getAllEmployees() {

		List<Employee> list = service.getAllEmp();

		return ResponseEntity.ok(new ApiResponse("SUCCESS", list));
	}

	@GetMapping("/{email}")
	public ResponseEntity<?> getEmployee(@PathVariable String email) {
		Optional<Employee> emp = service.getEmp(email);

		if (emp.isEmpty()) {
			return ResponseEntity.status(404).body(new ApiResponse("NOT_FOUND", null));
		}
		emp.get().setPass(null);
		return ResponseEntity.ok(new ApiResponse("SUCCESS", emp.get()));
	}

	@PutMapping("/update")
	public ResponseEntity<?> updateEmployee(@RequestBody Employee emp) {
		Optional<Employee> existing = service.getEmp(emp.getEmail());

		if (existing.isEmpty()) {
			return ResponseEntity.status(404).body(new ApiResponse("NOT_FOUND", null));
		}

		Employee dbEmp = existing.get();
		dbEmp.setName(emp.getName());
		dbEmp.setPhoneNo(emp.getPhoneNo());
		dbEmp.setAddress(emp.getAddress());
		dbEmp.setPosition(emp.getPosition());

		service.saveEmp(dbEmp);
		return ResponseEntity.ok(new ApiResponse("UPDATED", null));
	}
	
	@PutMapping("/updateProfile")
	public ResponseEntity<?> updateProfile(@RequestBody Employee emp) {

	    Optional<Employee> existing = service.getEmp(emp.getEmail());

	    if (existing.isEmpty()) {
	        return ResponseEntity.badRequest()
	            .body(new ApiResponse("NOT_FOUND", null));
	    }

	    Employee dbEmp = existing.get();
	    dbEmp.setPhoneNo(emp.getPhoneNo());
	    dbEmp.setAddress(emp.getAddress());

	    Employee updated = service.saveEmp(dbEmp);
	    updated.setPass(null);

	    return ResponseEntity.ok(new ApiResponse("SUCCESS", updated));
	}

	
	@DeleteMapping("/{email}")
	public ResponseEntity<?> deleteEmployee(@PathVariable String email) {
		Optional<Employee> emp = service.getEmp(email);

		if (emp.isEmpty()) {
			return ResponseEntity.status(404).body(new ApiResponse("NOT_FOUND", null));
		}
		service.deleteEmp(email);
		return ResponseEntity.ok(new ApiResponse("DELETED", null));
	}
	
	
	@GetMapping("/stats")
	public ResponseEntity<?> getAdminStats() {
	    return ResponseEntity.ok(
	        new ApiResponse("SUCCESS", service.getStats())
	    );
	}

}
