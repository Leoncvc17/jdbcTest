package com.example.jdbctest;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbctestApplication {

    private final String url = "jdbc:postgresql://localhost:5432/jdbctest";
    private final String user = "admin";
    private final String password = "secret123";

    // Richtiger Konstruktor (Name = Klassenname!)
    public JdbctestApplication() {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("PostgreSQL JDBC Driver nicht gefunden!");
        }
    }

    // MAIN Methode
    public static void main(String[] args) {
        System.out.println("Programm startet...");

        JdbctestApplication app = new JdbctestApplication();

        // Beispiel: INSERT
        app.insertUser("Leon Cvetanovic", 22);

        // Beispiel: SELECT
        List<String> users = app.getAllUsers();
        users.forEach(System.out::println);
    }

    // Verbindung herstellen
    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    // INSERT Methode
    public void insertUser(String name, int age) {
        String sql = "INSERT INTO users(name, age) VALUES (?, ?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, age);

            pstmt.executeUpdate();
            System.out.println("User erfolgreich eingefügt!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SELECT Methode
    public List<String> getAllUsers() {
        List<String> users = new ArrayList<>();
        String sql = "SELECT id, name, age FROM users";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");

                users.add(id + " | " + name + " | " + age);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return users;
    }
}
