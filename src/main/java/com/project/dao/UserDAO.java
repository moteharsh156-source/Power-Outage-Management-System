package com.project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.project.model.User;
import com.project.util.DBConnection;

public class UserDAO {

    // =========================================================
    // REGISTER USER
    // =========================================================

    public boolean reqisterUser(User user) throws Exception {

        boolean status = false;

        Connection conn = DBConnection.establishConnection();

        String query = "INSERT INTO users(full_name, email, password, phone, role) "
                     + "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = conn.prepareStatement(query);

        ps.setString(1, user.getFull_name());
        ps.setString(2, user.getEmail());
        ps.setString(3, user.getPassword());
        ps.setString(4, user.getPhone());
        ps.setString(5, user.getRole());

        int row = ps.executeUpdate();

        if (row > 0) {
            status = true;
        }

        ps.close();
        conn.close();

        return status;
    }


    // =========================================================
    // LOGIN USER
    // =========================================================

    public User Login(String email, String password) throws Exception {

        Connection conn = DBConnection.establishConnection();

        String query = "SELECT * FROM users WHERE email = ? AND password = ?";

        PreparedStatement ps = conn.prepareStatement(query);

        ps.setString(1, email);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        User us = null;

        if (rs.next()) {

            us = new User();

            us.setUser_id(rs.getInt("user_id"));
            us.setFull_name(rs.getString("full_name"));
            us.setEmail(rs.getString("email"));
            us.setPassword(rs.getString("password"));
            us.setPhone(rs.getString("phone"));
            us.setRole(rs.getString("role"));

        } else {

            System.out.println("❌ User Not Found");
        }

        rs.close();
        ps.close();
        conn.close();

        return us;
    }


    // =========================================================
    // CHECK EMAIL EXISTS
    // =========================================================

    public boolean isEmailExits(String email) throws Exception {

        Connection conn = DBConnection.establishConnection();

        String query = "SELECT * FROM users WHERE email = ?";

        PreparedStatement ps = conn.prepareStatement(query);

        ps.setString(1, email);

        ResultSet rs = ps.executeQuery();

        boolean exists = rs.next();

        rs.close();
        ps.close();
        conn.close();

        return exists;
    }


    // =========================================================
    // UPDATE PROFILE
    // =========================================================

    public boolean updateprofile(User us) throws Exception {

        boolean status = false;

        Connection conn = DBConnection.establishConnection();

        String query = "UPDATE users SET full_name = ?, email = ?, "
                     + "password = ?, phone = ? WHERE user_id = ?";

        PreparedStatement ps = conn.prepareStatement(query);

        ps.setString(1, us.getFull_name());
        ps.setString(2, us.getEmail());
        ps.setString(3, us.getPassword());
        ps.setString(4, us.getPhone());
        ps.setInt(5, us.getUser_id());

        int row = ps.executeUpdate();

        if (row > 0) {
            status = true;
        }

        ps.close();
        conn.close();

        return status;
    }


    // =========================================================
    // GET ALL USERS
    // =========================================================

    public List<User> getAllUsers() throws Exception {

        List<User> users = new ArrayList<>();

        Connection conn = DBConnection.establishConnection();

        String query = "SELECT * FROM users";

        PreparedStatement ps = conn.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            User user = new User();

            user.setUser_id(rs.getInt("user_id"));
            user.setFull_name(rs.getString("full_name"));
            user.setEmail(rs.getString("email"));
            user.setPhone(rs.getString("phone"));
            user.setStatus(rs.getString("status"));
            user.setRole(rs.getString("role"));

            users.add(user);
        }

        rs.close();
        ps.close();
        conn.close();

        return users;
    }
}