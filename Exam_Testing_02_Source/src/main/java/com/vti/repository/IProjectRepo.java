package com.vti.repository;

import java.util.List;

import com.vti.entity.Project;

public interface IProjectRepo {
	public List<Project> findAll();
}
