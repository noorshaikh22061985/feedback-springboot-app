package com.example.feedbackapp.entity;

import java.util.ArrayList;
import java.util.List;

public class Project {
	
	int projectId;
    String title;
    List<String> skills = new ArrayList<String>();
    
    
	public Project(int projectId, String title, List<String> skills) {
		super();
		this.projectId = projectId;
		this.title = title;
		this.skills = skills;
	}
	
	public int getProjectId() {
		return projectId;
	}
	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public List<String> getSkills() {
		return skills;
	}
	public void setSkills(List<String> skills) {
		this.skills = skills;
	}

}
