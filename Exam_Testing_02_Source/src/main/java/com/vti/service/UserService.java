package com.vti.service;

import java.util.List;
import com.vti.entity.User;
import com.vti.repository.UserRepo;


public class UserService implements IUserService {
	private UserRepo repo = new UserRepo();

	public List<User> getUsersByProject(String projectName) {
		try {
			return repo.findUsersByProjectName(projectName);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return null;
	}

	public User login(String email, String pass) {
		if (!Validation.isValidEmail(email))
			System.out.println("Email invalid");
		if (!Validation.isValidPassword(pass))
			System.out.println("Password invalid");
		try {
			return repo.findByEmailAndPassword(email, pass);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return null;
	}

	public void createUser(User u) {
		if (!Validation.isValidEmail(u.getEmail()))
			System.out.println("Email invalid");
		if (!Validation.isValidFullName(u.getFullName()))
			System.out.println("Name invalid");
		try {
			repo.insertUser(u);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
