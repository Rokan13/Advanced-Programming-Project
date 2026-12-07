package cse.bubt.edu.vehicle_parts;

import java.sql.*;

public class DatabaseManager {
    private static final String URL = "jdbc:sqlite:garage.db";

    // creates the users table (runs once when the program starts)
    public static void init() {
        try (Connection c = DriverManager.getConnection(URL); Statement st = c.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS users(username TEXT PRIMARY KEY, email TEXT, password TEXT)");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // save a new user; returns false if the username already exists
    public static boolean register(String user, String email, String pass) {
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement ps = c.prepareStatement("INSERT INTO users VALUES(?,?,?)")) {
            ps.setString(1, user); ps.setString(2, email); ps.setString(3, pass);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) { return false; }
    }

    public static boolean login(String user, String pass) {
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement ps = c.prepareStatement("SELECT 1 FROM users WHERE username=? AND password=?")) {
            ps.setString(1, user); ps.setString(2, pass);
            return ps.executeQuery().next();
        } catch (SQLException e) { return false; }
    }
}