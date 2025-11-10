package com.example.sms.dao;

import com.example.sms.model.User;
import com.example.sms.util.DBUtil;

import java.sql.*;

public class UserDAO {

    public User validate(String username, String password) {

        String sql = "SELECT id, username, full_name, role FROM faculty_users WHERE username=? AND password=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try(ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("full_name"),
                            rs.getString("role")
                    );
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
