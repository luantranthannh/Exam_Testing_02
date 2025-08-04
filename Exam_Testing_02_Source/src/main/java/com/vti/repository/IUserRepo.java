package com.vti.repository;

import java.util.List;

import com.vti.entity.User;

public interface IUserRepo {
	public List<User> findUsersByProjectName(String projectName);
	public User findByEmailAndPassword(String email, String password);
	public void insertUser(User user);
}
