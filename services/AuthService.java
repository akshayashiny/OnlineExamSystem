
package services;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import models.*;
import utils.DatabaseManager;

public class AuthService {

    private static final String ADMIN_USERNAME = "admin01";
    private static final String ADMIN_PASSWORD = "admin123";
    private static final String ADMIN_NAME = "Administrator";

    // Constructor: Initialize database and create default admin
    public AuthService() throws IOException {

        DatabaseManager.initializeDatabase();

        createDefaultAdmin();
    }

    // Create default admin if it does not exist
    private void createDefaultAdmin() throws IOException {

        String checkSQL =
                "SELECT COUNT(*) FROM users WHERE role = 'Admin'";

        String insertSQL =
                "INSERT INTO users (username, password, name, role) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement checkStmt =
                     connection.prepareStatement(checkSQL);
             ResultSet rs = checkStmt.executeQuery()) {

            if (rs.next() && rs.getInt(1) == 0) {

                try (PreparedStatement insertStmt =
                             connection.prepareStatement(insertSQL)) {

                    insertStmt.setString(1, ADMIN_USERNAME);
                    insertStmt.setString(2, ADMIN_PASSWORD);
                    insertStmt.setString(3, ADMIN_NAME);
                    insertStmt.setString(4, "Admin");

                    insertStmt.executeUpdate();

                    System.out.println("Default Admin Created!");
                }
            }

        } catch (SQLException e) {
            throw new IOException(
                    "Unable to create default admin: " + e.getMessage(), e
            );
        }
    }

    // Validate registration input
    private boolean isValidInput(String value) {

        return value != null &&
                !value.trim().isEmpty() &&
                !value.contains("|") &&
                !value.contains("\n") &&
                !value.contains("\r");
    }

    // Register a new student
    public boolean registerStudent(
            String username,
            String password,
            String name) throws IOException {

        if (!isValidInput(username) ||
                !isValidInput(password) ||
                !isValidInput(name)) {

            return false;
        }

        username = username.trim();
        name = name.trim();

        if (username.length() > 50 ||
                password.length() > 100 ||
                name.length() > 100) {

            return false;
        }

        String checkSQL =
                "SELECT username FROM users " +
                "WHERE username = ? COLLATE NOCASE";

        String insertSQL =
                "INSERT INTO users (username, password, name, role) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseManager.getConnection()) {

            // Check duplicate username
            try (PreparedStatement checkStmt =
                         connection.prepareStatement(checkSQL)) {

                checkStmt.setString(1, username);

                try (ResultSet rs = checkStmt.executeQuery()) {

                    if (rs.next()) {
                        return false;
                    }
                }
            }

            // Insert student into database
            try (PreparedStatement insertStmt =
                         connection.prepareStatement(insertSQL)) {

                insertStmt.setString(1, username);
                insertStmt.setString(2, password);
                insertStmt.setString(3, name);
                insertStmt.setString(4, "Student");

                insertStmt.executeUpdate();

                System.out.println("Student Registered Successfully!");

                return true;
            }

        } catch (SQLException e) {

            throw new IOException(
                    "Student registration failed: " + e.getMessage(), e
            );
        }
    }

    // Student login
    public User loginStudent(
            String username,
            String password) {

        return login(username, password, "Student");
    }

    // Admin login
    public User loginAdmin(
            String username,
            String password) {

        return login(username, password, "Admin");
    }

    // Common login method
    private User login(
            String username,
            String password,
            String role) {

        if (username == null || password == null) {
            return null;
        }

        String sql =
                "SELECT username, password, name, role " +
                "FROM users " +
                "WHERE username = ? COLLATE NOCASE " +
                "AND password = ? AND role = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement stmt =
                     connection.prepareStatement(sql)) {

            stmt.setString(1, username.trim());
            stmt.setString(2, password);
            stmt.setString(3, role);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    String dbUsername = rs.getString("username");
                    String dbPassword = rs.getString("password");
                    String dbName = rs.getString("name");

                    if (role.equals("Student")) {
                        return new Student(
                                dbUsername, dbPassword, dbName
                        );
                    }

                    if (role.equals("Admin")) {
                        return new Admin(
                                dbUsername, dbPassword, dbName
                        );
                    }
                }
            }

        } catch (SQLException e) {

            System.out.println("Login Error: " + e.getMessage());
        }

        return null;
    }

    // Get all registered users
    public ArrayList<User> getAllUsers() {

        ArrayList<User> users = new ArrayList<>();

        String sql =
                "SELECT username, password, name, role FROM users";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement stmt =
                     connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                String username = rs.getString("username");
                String password = rs.getString("password");
                String name = rs.getString("name");
                String role = rs.getString("role");

                if (role.equals("Student")) {

                    users.add(
                            new Student(username, password, name)
                    );

                } else if (role.equals("Admin")) {

                    users.add(
                            new Admin(username, password, name)
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Unable to retrieve users: " + e.getMessage()
            );
        }

        return users;
    }
}
