package com.vti.entity;

public class Admin extends User {
    public Admin(int id, String fullName, String email, String password) {
        super(id, fullName, email, password);
    }

    @Override
    public String getRole() {
        return "Admin";
    }
}

