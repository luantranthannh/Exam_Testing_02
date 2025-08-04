package com.vti.entity;

public class Leader extends User {
    private int numberOfProject;

    public Leader(int id, String fullName, String email, String password, int numberOfProject) {
        super(id, fullName, email, password);
        this.numberOfProject = numberOfProject;
    }

    @Override
    public String getRole() {
        return "Leader";
    }

	public int getNumberOfProject() {
		return numberOfProject;
	}

	public void setNumberOfProject(int numberOfProject) {
		this.numberOfProject = numberOfProject;
	}
   
}
