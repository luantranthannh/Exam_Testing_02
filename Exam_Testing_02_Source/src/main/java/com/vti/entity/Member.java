package com.vti.entity;

public class Member extends User {
    private int projectId;
    private String skill;

    public Member(int id, String fullName, String email, String password, int projectId, String skill) {
        super(id, fullName, email, password);
        this.projectId = projectId;
        this.skill = skill;
    }

    @Override
    public String getRole() {
        return "Member";
    }

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getSkill() {
		return skill;
	}

	public void setSkill(String skill) {
		this.skill = skill;
	}

}
