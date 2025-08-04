package com.vti.frontend;

import java.util.Scanner;

import com.vti.controller.ProjectController;
import com.vti.controller.UserController;
import com.vti.entity.Leader;
import com.vti.entity.Member;
import com.vti.entity.User;

public class ProgramExamTesting02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		UserController uc = new UserController();
		ProjectController pc = new ProjectController();

		while (true) {
			System.out.println("1.List Projects");
			System.out.println("2.List Users of a Project");
			System.out.println("3.Login");
			System.out.println("4.Create User (Admin only)");
			System.out.println("0.Exit");
			System.out.print("Choose >");
			int c = Integer.parseInt(sc.nextLine());
			switch (c) {
			case 1:
				pc.listProjects();
				break;
			case 2:
				System.out.print("Project name: ");
				String pn = sc.nextLine();
				uc.showUsersByProject(pn);
				break;
			case 3:
				System.out.print("Email: ");
				String e = sc.nextLine();
				System.out.print("Pass: ");
				String p = sc.nextLine();
				User u = uc.doLogin(e, p);
				System.out.println(u == null ? "Login failed" : "Hello " + u.getFullName());
				break;
			case 4:
				System.out.print("Admin email: ");
				String ae = sc.nextLine();
				System.out.print("Admin pass: ");
				String ap = sc.nextLine();
				User admin = uc.doLogin(ae, ap);
				if (admin == null || !admin.getRole().equals("Admin")) {
					System.out.println("Permission denied");
					break;
				}
				System.out.print("New user type (Member/Leader): ");
				String t = sc.nextLine();
				System.out.print("Full name: ");
				String fn = sc.nextLine();
				System.out.print("Email: ");
				String ne = sc.nextLine();
				System.out.print("Password (default 12345678): ");
				String np = "12345678";
				User nu;
				if (t.equals("Leader"))
					nu = new Leader(0, fn, ne, np, 0);
				else
					nu = new Member(0, fn, ne, np, 0, "");
				uc.doCreateUser(nu);
				System.out.println("Created.");
				break;
			case 0:
				return;
			}
		}
	}
}
