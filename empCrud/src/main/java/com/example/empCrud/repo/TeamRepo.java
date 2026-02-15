package com.example.empCrud.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.empCrud.entity.Team;

@Repository
public interface TeamRepo extends JpaRepository<Team, Long> {
	Optional<Team> findByName(String name);

}
