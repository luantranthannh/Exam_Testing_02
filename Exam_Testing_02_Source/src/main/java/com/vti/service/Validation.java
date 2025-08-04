package com.vti.service;

public class Validation {
	public static boolean isValidEmail(String email) {
	    return email.matches("^[\\w._%+-]+@[\\w.-]+\\.[A-Za-z]{2,6}$");
	}

    public static boolean isValidPassword(String password) {
        return password.matches("^(?=.*[A-Z]).{6,10}$");
    }

    public static boolean isValidFullName(String name) {
        return name.matches("^[\\p{L} ]+$");
    }
}
