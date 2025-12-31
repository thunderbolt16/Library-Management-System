package com.library.dao;

import com.library.model.Admin;
import com.library.model.Member;
import com.library.model.User;
import java.sql.*;

public class UserDAO {

    public void addUser(User user) throws SQLException {
        String sql = "INSERT INTO users(name, email, password, role) VALUES(?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getPassword());
            pstmt.setString(4, user.getRole());
            pstmt.executeUpdate();
        }
    }

    public User getUserByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM users WHERE email = ?";
        try (Connection conn = DatabaseManager.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, email);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String role = rs.getString("role");
                    if ("ADMIN".equals(role)) {
                        return new Admin(rs.getInt("id"), rs.getString("name"), rs.getString("email"),
                                rs.getString("password"));
                    } else {
                        return new Member(rs.getInt("id"), rs.getString("name"), rs.getString("email"),
                                rs.getString("password"));
                    }
                }
            }
        }
        return null;
    }
}
