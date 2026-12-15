
package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserSetup {

    public static void main(String[] args) {

        String sql = "INSERT OR IGNORE INTO users (username, password) VALUES (?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, "admin");
            statement.setString(2, "admin123");

            statement.executeUpdate();

            System.out.println("Default user created successfully!");
            System.out.println("Username: admin");
            System.out.println("Password: admin123");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

