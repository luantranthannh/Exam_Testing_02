package com.vti.controller;

import java.util.List;

import com.vti.entity.User;
import com.vti.service.UserService;

public class UserController {
	private UserService service=new UserService();

    public void showUsersByProject(String projectName){
        List<User> list=service.getUsersByProject(projectName);
        System.out.println("| ID | Name           | Role   |");
        System.out.println("--------------------------------");
        for(User u:list){
            System.out.printf("|%3d| %-15s| %-7s|\n", u.getId(),u.getFullName(),u.getRole());
        }
    }

    public User doLogin(String email,String pass){
        return service.login(email,pass);
    }

    public void doCreateUser(User u){
        service.createUser(u);
    }
}
