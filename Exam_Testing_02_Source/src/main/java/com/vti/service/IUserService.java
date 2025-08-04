package com.vti.service;

import java.util.List;

import com.vti.entity.User;

public interface IUserService {
	public List<User> getUsersByProject(String projectName);
	public User login(String email, String pass);
	public void createUser(User u);
}
