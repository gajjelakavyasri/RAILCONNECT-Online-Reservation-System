
package com.example;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private final Color NAVY = new Color(16, 42, 67);
    private final Color TEAL = new Color(22, 125, 154);
    private final Color LIGHT = new Color(244, 247, 250);

    public LoginFrame() {

        setTitle("RailConnect | Online Reservation System");
        setSize(850, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));
        mainPanel.setBackground(Color.WHITE);

        // LEFT PANEL
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(NAVY);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(75, 35, 40, 35));

        JLabel brand = new JLabel("RAILCONNECT");
        brand.setFont(new Font("Arial", Font.BOLD, 29));
        brand.setForeground(Color.WHITE);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel tagline = new JLabel("Your Journey, Our Priority");
        tagline.setFont(new Font("Arial", Font.PLAIN, 16));
        tagline.setForeground(new Color(190, 215, 230));
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel trainIcon = new JLabel("🚆");
        trainIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 75));
        trainIcon.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel welcome = new JLabel("<html>Travel smarter.<br>Travel better.</html>");
        welcome.setFont(new Font("Arial", Font.BOLD, 27));
        welcome.setForeground(Color.WHITE);
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
            "<html>Book your tickets and manage<br>your journeys with ease.</html>"
        );
        description.setFont(new Font("Arial", Font.PLAIN, 15));
        description.setForeground(new Color(205, 220, 232));
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        leftPanel.add(brand);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(tagline);
        leftPanel.add(Box.createVerticalStrut(65));
        leftPanel.add(trainIcon);
        leftPanel.add(Box.createVerticalStrut(25));
        leftPanel.add(welcome);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(description);

        // RIGHT PANEL
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(LIGHT);
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(65, 50, 45, 50));

        JLabel loginTitle = new JLabel("Welcome Back!");
        loginTitle.setFont(new Font("Arial", Font.BOLD, 27));
        loginTitle.setForeground(NAVY);
        loginTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Login to access your account");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel usernameLabel = new JLabel("USERNAME");
        styleLabel(usernameLabel);

        usernameField = new JTextField();
        styleField(usernameField);

        JLabel passwordLabel = new JLabel("PASSWORD");
        styleLabel(passwordLabel);

        passwordField = new JPasswordField();
        styleField(passwordField);

        JButton loginButton = new JButton("LOGIN TO CONTINUE");
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(TEAL);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginButton.setMaximumSize(new Dimension(320, 45));
        loginButton.setPreferredSize(new Dimension(320, 45));

        loginButton.addActionListener(e -> login());

        JLabel footer = new JLabel("Secure Railway Reservation Portal");
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setForeground(Color.GRAY);
        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        rightPanel.add(loginTitle);
        rightPanel.add(Box.createVerticalStrut(8));
        rightPanel.add(subtitle);
        rightPanel.add(Box.createVerticalStrut(35));
        rightPanel.add(usernameLabel);
        rightPanel.add(Box.createVerticalStrut(8));
        rightPanel.add(usernameField);
        rightPanel.add(Box.createVerticalStrut(20));
        rightPanel.add(passwordLabel);
        rightPanel.add(Box.createVerticalStrut(8));
        rightPanel.add(passwordField);
        rightPanel.add(Box.createVerticalStrut(30));
        rightPanel.add(loginButton);
        rightPanel.add(Box.createVerticalStrut(35));
        rightPanel.add(footer);

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);
    }

    private void styleLabel(JLabel label) {
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(NAVY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setMaximumSize(new Dimension(320, 42));
        field.setPreferredSize(new Dimension(320, 42));
        field.setBackground(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 220, 230)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void login() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter both username and password."
            );
            return;
        }

        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, password);

            ResultSet result = statement.executeQuery();

            if (result.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                dispose();
                new DashboardFrame().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this,
                "Database Error: " + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}
