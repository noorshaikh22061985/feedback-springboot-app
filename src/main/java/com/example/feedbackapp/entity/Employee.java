package com.example.feedbackapp.entity;

import java.util.ArrayList;
import java.util.List;

public class Employee {
	
	int id;
    String name;
    Department department;
    List<Project> projects = new ArrayList<Project>();
    
    
	public Employee(int id, String name, Department department, List<Project> projects) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
		this.projects = projects;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Department getDepartment() {
		return department;
	}
	public void setDepartment(Department department) {
		this.department = department;
	}
	public List<Project> getProjects() {
		return projects;
	}
	public void setProjects(List<Project> projects) {
		this.projects = projects;
	}

}
