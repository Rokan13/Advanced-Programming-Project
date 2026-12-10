package cse.bubt.edu.vehicle_parts;

import java.sql.*;

public class DatabaseManager {
    private static final String URL = "jdbc:sqlite:garage.db";

    // creates the users table and repairs an old table that has no email column
    public static void init() {
        try (Connection c = DriverManager.getConnection(URL); Statement st = c.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS users(" +
                    "username TEXT PRIMARY KEY, email TEXT, password TEXT)");

            // old garage.db may have a users table without the email column
            boolean hasEmail = false;
            try (ResultSet rs = st.executeQuery("PRAGMA table_info(users)")) {
                while (rs.next()) {
                    if ("email".equalsIgnoreCase(rs.getString("name"))) {
                        hasEmail = true;
                    }
                }
            }
            if (!hasEmail) {
                st.execute("ALTER TABLE users ADD COLUMN email TEXT");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // true if the username is already taken
    public static boolean userExists(String user) {
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement ps = c.prepareStatement("SELECT 1 FROM users WHERE username=?")) {
            ps.setString(1, user);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // save a new user; returns false if anything goes wrong (see console for the reason)
    public static boolean register(String user, String email, String pass) {
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement ps = c.prepareStatement(
                     "INSERT INTO users(username, email, password) VALUES(?,?,?)")) {
            ps.setString(1, user);
            ps.setString(2, email);
            ps.setString(3, pass);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean login(String user, String pass) {
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement ps = c.prepareStatement(
                     "SELECT 1 FROM users WHERE username=? AND password=?")) {
            ps.setString(1, user);
            ps.setString(2, pass);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}