package com.trainreservation.dao;

import com.trainreservation.db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.mindrot.jbcrypt.BCrypt;

public class UserDAO {

    // Login using BCrypt
    public boolean login(String username, String password) {

        String sql = "SELECT password FROM users WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String hashedPassword = rs.getString("password");
                    return BCrypt.checkpw(password, hashedPassword);
                }
            }

        } catch (Exception e) {
            System.out.println("Login Error: " + e.getMessage());
        }

        return false;
    }

    // Get role after successful login
    public String getRole(String username, String password) {

        if (!login(username, password)) {
            return null;
        }

        String sql = "SELECT role FROM users WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("role");
                }
            }

        } catch (Exception e) {
            System.out.println("Role Error: " + e.getMessage());
        }

        return null;
    }

    // Register a new user with hashed password
    public boolean registerUser(String username, String password,
                                String fullName, String email, String phone) {

        String sql = "INSERT INTO users "
                + "(username, password, full_name, email, phone, role) "
                + "VALUES (?, ?, ?, ?, ?, 'CUSTOMER')";

        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt(12));

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, hashedPassword);
            ps.setString(3, fullName);
            ps.setString(4, email);
            ps.setString(5, phone);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Registration Error: " + e.getMessage());
            return false;
        }
    }

    // Get user ID after successful login
    public int getUserId(String username, String password) {

        if (!login(username, password)) {
            return -1;
        }

        String sql = "SELECT user_id FROM users WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("user_id");
                }
            }

        } catch (Exception e) {
            System.out.println("User ID Fetch Error: " + e.getMessage());
        }

        return -1;
    }

    // One-time migration of existing plain-text passwords
    public boolean migrateExistingPasswords() {

        String selectSql = "SELECT user_id, password FROM users";
        String updateSql = "UPDATE users SET password = ? WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                List<Integer> ids = new ArrayList<>();
                List<String> passwords = new ArrayList<>();

                try (PreparedStatement ps = con.prepareStatement(selectSql);
                     ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {
                        ids.add(rs.getInt("user_id"));
                        passwords.add(rs.getString("password"));
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(updateSql)) {

                    for (int i = 0; i < ids.size(); i++) {

                        String oldPassword = passwords.get(i);

                        if (oldPassword == null
                                || oldPassword.startsWith("$2a$")
                                || oldPassword.startsWith("$2b$")
                                || oldPassword.startsWith("$2y$")) {
                            continue;
                        }

                        String hashedPassword =
                                BCrypt.hashpw(oldPassword, BCrypt.gensalt(12));

                        ps.setString(1, hashedPassword);
                        ps.setInt(2, ids.get(i));
                        ps.addBatch();
                    }

                    ps.executeBatch();
                }

                con.commit();
                return true;

            } catch (Exception e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }

        } catch (Exception e) {
            System.out.println("Password Migration Error: " + e.getMessage());
            return false;
        }
    }
}