package com.vti.service;

import com.vti.repository.*;
import java.util.List;

import com.vti.entity.*;

public class ProjectService implements IProjectService {
	private IProjectRepo repo = new ProjectRepo();

	public List<Project> getAllProjects() {
		return repo.findAll();
	}
}
