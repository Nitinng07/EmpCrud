package com.example.empCrud.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.empCrud.entity.Employee;
import com.example.empCrud.entity.Team;
import com.example.empCrud.repo.EmpRepository;
import com.example.empCrud.repo.TeamRepo;

@Service
public class TeamService {

	private TeamRepo repo;
	
	@Autowired
	private EmpRepository employeeRepository;

	public TeamService(TeamRepo tr) {
		repo = tr;
	}
	
	public Team createTeam( Team team) {
		return repo.save(team) ;
	}
	
	public List<Team> getAllTeams(){
		return repo.findAll();
	}
	
	public Optional<Team> getTeamById(Long id) {
		return repo.findById(id) ;
	}
	
	public void deleteTeam(Long id) {
		repo.deleteById(id);
	}
	
	public Optional<Team> existsByName(String name) {
		return repo.findByName(name);
	}
	
	public String addMember(Long teamId , String email) {
		Optional<Team> teamOpt = repo.findById(teamId);
	    Optional<Employee> empOpt = employeeRepository.findById(email);

	    if (teamOpt.isEmpty() || empOpt.isEmpty()) {
	        return "NOT_FOUND";
	    }

	    Employee emp = empOpt.get();
	    Team team = teamOpt.get();

	    emp.setTeam(team);
	    employeeRepository.save(emp);

	    return "ADDED";
	}
	
	
	public String remMember(Long teamId , String email ) {
		Optional<Team> to = repo.findById(teamId);
		Optional<Employee> eo = employeeRepository.findById(email);
		
		if(to.isEmpty() || eo.isEmpty()) {
			return "NOT_FOUND" ;
		}
		
		Employee employee = eo.get();
		employee.setTeam(null);
		employeeRepository.save(employee);
		
		return "REMOVED" ;
	}
}
