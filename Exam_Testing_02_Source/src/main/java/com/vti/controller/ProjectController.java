package com.vti.controller;

import com.vti.entity.Project;
import com.vti.service.IProjectService;
import com.vti.service.ProjectService;

public class ProjectController {
	private IProjectService service = new ProjectService();

	public void listProjects() {
		for (Project p : service.getAllProjects()) {
			System.out.println(p);
		}
	}
}
