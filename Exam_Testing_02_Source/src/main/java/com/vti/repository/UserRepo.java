package com.vti.repository;

import java.sql.*;
import java.util.*;
import com.vti.entity.*;
import com.vti.utils.JDBCUtils;

public class UserRepo implements IUserRepo {
	public List<User> findUsersByProjectName(String projectName) {
		try {
			Connection c = JDBCUtils.getConnection();
			String sql = "SELECT u.* FROM users u JOIN projects p ON u.id = p.leader_id OR u.project_id = p.project_id WHERE p.project_name = ?";
			PreparedStatement st = c.prepareStatement(sql);

			st.setString(1, projectName);
			ResultSet rs = st.executeQuery();
			List<User> list = new ArrayList<>();

			while (rs.next()) {
				String role = rs.getString("role");
				if ("Leader".equals(role)) {
					list.add(new Leader(rs.getInt("id"), rs.getString("full_name"), rs.getString("email"),
							rs.getString("password"), rs.getInt("number_of_project")));
				} else if ("Member".equals(role)) {
					list.add(new Member(rs.getInt("id"), rs.getString("full_name"), rs.getString("email"),
							rs.getString("password"), rs.getInt("project_id"), rs.getString("skill")));
				}
			}
			return list;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;

	}

	public User findByEmailAndPassword(String email, String password) {
        try {
		  Connection c=JDBCUtils.getConnection();
		  String sql="SELECT * FROM users WHERE email=? AND password=?";
		  PreparedStatement st=c.prepareStatement(sql);

          st.setString(1,email); 
		  st.setString(2,password);
          ResultSet rs=st.executeQuery();

          if(!rs.next()) return null;
          String role=rs.getString("role");
          if("Admin".equals(role)) {
        	    Admin admin = new Admin(rs.getInt("id"), rs.getString("full_name"), email, password);
        	    return admin;
        	}
        	if("Leader".equals(role)) {
        	    Leader leader = new Leader(rs.getInt("id"), rs.getString("full_name"), email, password, rs.getInt("number_of_project"));
        	    return leader;
        	}
          return new Member(rs.getInt("id"), rs.getString("full_name"), email, password, rs.getInt("project_id"), rs.getString("skill"));
        }
		catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
    }

	public void insertUser(User user) {
    try {
		Connection c = JDBCUtils.getConnection();
		String sql = "INSERT INTO users(full_name, email, password, role, number_of_project, project_id, skill) " +
					"VALUES(?, ?, ?, ?, ?, ?, ?)";
		PreparedStatement stmt = c.prepareStatement(sql);
 
        // Common fields
        stmt.setString(1, user.getFullName());
        stmt.setString(2, user.getEmail());
        stmt.setString(3, user.getPassword());
        stmt.setString(4, user.getRole());

        // Leader-specific field
        Integer numberOfProject = (user instanceof Leader) ? ((Leader) user).getNumberOfProject() : null;
        if (numberOfProject != null) {
            stmt.setInt(5, numberOfProject);
        } else {
            stmt.setNull(5, Types.INTEGER);
        }

        // Member-specific fields
        Integer projectId = (user instanceof Member) ? ((Member) user).getProjectId() : null;
        String skill = (user instanceof Member) ? ((Member) user).getSkill() : null;

        if (projectId != null) {
            stmt.setInt(6, projectId);
        } else {
            stmt.setNull(6, Types.INTEGER);
        }

        if (skill != null) {
            stmt.setString(7, skill);
        } else {
            stmt.setNull(7, Types.VARCHAR);
        }

        stmt.executeUpdate();
    } catch (SQLException e) {
		e.printStackTrace();
	}
}

}
