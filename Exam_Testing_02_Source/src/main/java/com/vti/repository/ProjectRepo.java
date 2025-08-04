package com.vti.repository;

import java.sql.*;
import java.util.*;
import com.vti.entity.*;
import com.vti.utils.JDBCUtils;

public class ProjectRepo implements IProjectRepo {
	public List<Project> findAll() {
		try {
		Connection c = JDBCUtils.getConnection();
		String sql = "SELECT * FROM projects";
		Statement st = c.createStatement();
		ResultSet rs = st.executeQuery(sql);
			List<Project> ps = new ArrayList<>();
			while (rs.next()) {
				Project p = new Project();
				p.setProjectId(rs.getInt("project_id"));
				p.setProjectName(rs.getString("project_name"));
				p.setSize(rs.getInt("size"));
				p.setLeaderId(rs.getInt("leader_id"));
				ps.add(p);
			}
			return ps;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
