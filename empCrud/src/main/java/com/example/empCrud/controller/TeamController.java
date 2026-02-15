package com.example.empCrud.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.empCrud.dto.ApiResponse;
import com.example.empCrud.entity.Team;
import com.example.empCrud.service.TeamService;

@RestController
@RequestMapping("/teams")
public class TeamController {

	@Autowired
	private TeamService ser ;
	
	@PostMapping
	public ResponseEntity<?> addTeam(@RequestBody Team team){
		if(ser.existsByName(team.getName()).isPresent()) {
		    return ResponseEntity.badRequest()
		        .body(new ApiResponse("TEAM_EXISTS", null));
		}
		else {
			Team saveTeam = ser.createTeam(team);
			return ResponseEntity.ok(new ApiResponse("ADDED", saveTeam)) ;
		}
	}
	
	@GetMapping
	public ResponseEntity<?> getAllTeams(){
		List<Team> all = ser.getAllTeams();
		return ResponseEntity.ok(new ApiResponse("SUCCESS", all)) ;
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> getTeam(@PathVariable Long id){
		Optional<Team> team = ser.getTeamById(id);

		if(team.isPresent()) {
		    return ResponseEntity.ok(new ApiResponse("SUCCESS", team.get()));
		} else {
		    return ResponseEntity.badRequest()
		        .body(new ApiResponse("NOT_FOUND", null));
		}

	}
	
	@PostMapping("/{teamId}/add-member")
	public ResponseEntity<?> addMember(
	        @PathVariable Long teamId,
	        @RequestParam String email) {

	    String result = ser.addMember(teamId, email);

	    if (result.equals("ADDED")) {
	        return ResponseEntity.ok(new ApiResponse("MEMBER_ADDED", null));
	    } else {
	        return ResponseEntity.badRequest()
	                .body(new ApiResponse("NOT_FOUND", null));
	    }
	}

	
	@DeleteMapping("/{teamId}/remMem")
	public ResponseEntity<?> remMem( @PathVariable Long teamId , @RequestParam String email ){
		String result = ser.remMember(teamId, email) ;
		
		if(result.equals("REMOVED")) {
			return ResponseEntity.ok(new ApiResponse("REMOVED", null));
		}else {
			return ResponseEntity.badRequest().body(new ApiResponse("NOT_REMOVED", null)) ;
		}
	}
}
