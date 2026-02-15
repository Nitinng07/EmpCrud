package com.example.empCrud.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Team {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id ;
	
	private String name ;
	
	private String project ;
	
	@OneToOne
	private Employee tl ;
	
	@ManyToOne
	private Employee manager ;
	
	@OneToMany(mappedBy = "team")
	private List<Employee> members ;
	
	public Team() {
		// TODO Auto-generated constructor stub
	}

	public Team( String name, String project, Employee tl, Employee manager, List<Employee> members) {
		this.name = name;
		this.project = project;
		this.tl = tl;
		this.manager = manager;
		this.members = members;
	}

	public Long getId() {
		return id;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getProject() {
		return project;
	}

	public void setProject(String project) {
		this.project = project;
	}

	public Employee getTl() {
		return tl;
	}

	public void setTl(Employee tl) {
		this.tl = tl;
	}

	public Employee getManager() {
		return manager;
	}

	public void setManager(Employee manager) {
		this.manager = manager;
	}

	public List<Employee> getMembers() {
		return members;
	}

	public void setMembers(List<Employee> members) {
		this.members = members;
	}

	@Override
	public String toString() {
		return "Team [id=" + id + ", name=" + name + ", project=" + project + ", tl=" + tl + ", manager=" + manager
				+ ", members=" + members + "]";
	}
	
	
	
}
