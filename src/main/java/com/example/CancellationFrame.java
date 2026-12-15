
package com.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CancellationFrame extends JFrame {

    private JTextField pnrField;
    private JTextArea detailsArea;
    private JButton searchButton;
    private JButton cancelButton;

    private String currentPNR = null;

    private final Color NAVY = new Color(16, 42, 67);
    private final Color TEAL = new Color(22, 125, 154);
    private final Color RED = new Color(190, 65, 65);
    private final Color LIGHT = new Color(244, 247, 250);

    public CancellationFrame() {

        setTitle("RailConnect | Cancel Ticket");
        setSize(800, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(LIGHT);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(22, 35, 22, 35));

        JLabel brand = new JLabel("RAILCONNECT");
        brand.setFont(new Font("Arial", Font.BOLD, 23));
        brand.setForeground(Color.WHITE);

        JLabel headerText = new JLabel("CANCELLATION PORTAL");
        headerText.setFont(new Font("Arial", Font.BOLD, 13));
        headerText.setForeground(new Color(190, 215, 230));

        header.add(brand, BorderLayout.WEST);
        header.add(headerText, BorderLayout.EAST);

        // CONTENT
        JPanel content = new JPanel();
        content.setBackground(LIGHT);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(35, 55, 25, 55));

        JLabel title = new JLabel("Cancel Your Reservation");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(NAVY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "Enter your PNR number to retrieve your booking details."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(title);
        content.add(Box.createVerticalStrut(10));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(28));

        // SEARCH PANEL
        JPanel searchPanel = new JPanel(new BorderLayout(15, 0));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new EmptyBorder(22, 25, 22, 25));

        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));

        JLabel pnrLabel = new JLabel("PNR NUMBER");
        pnrLabel.setFont(new Font("Arial", Font.BOLD, 12));
        pnrLabel.setForeground(NAVY);

        pnrField = new JTextField();
        pnrField.setFont(new Font("Arial", Font.PLAIN, 15));
        pnrField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 220, 230)),
            new EmptyBorder(8, 10, 8, 10)
        ));
        pnrField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        inputPanel.add(pnrLabel);
        inputPanel.add(Box.createVerticalStrut(8));
        inputPanel.add(pnrField);

        searchButton = new JButton("SEARCH BOOKING");
        styleButton(searchButton, TEAL);

        searchPanel.add(inputPanel, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);

        content.add(searchPanel);
        content.add(Box.createVerticalStrut(25));

        // DETAILS PANEL
        JPanel detailsPanel = new JPanel(new BorderLayout());
        detailsPanel.setBackground(Color.WHITE);
        detailsPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 228, 235)),
            new EmptyBorder(20, 25, 20, 25)
        ));

        JLabel detailsTitle = new JLabel("RESERVATION DETAILS");
        detailsTitle.setFont(new Font("Arial", Font.BOLD, 16));
        detailsTitle.setForeground(NAVY);

        detailsArea = new JTextArea(
            "Your reservation details will appear here after searching your PNR."
        );
        detailsArea.setFont(new Font("Arial", Font.PLAIN, 14));
        detailsArea.setForeground(new Color(70, 80, 90));
        detailsArea.setBackground(Color.WHITE);
        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        detailsArea.setBorder(new EmptyBorder(15, 5, 10, 5));

        detailsPanel.add(detailsTitle, BorderLayout.NORTH);
        detailsPanel.add(new JScrollPane(detailsArea), BorderLayout.CENTER);

        content.add(detailsPanel);
        content.add(Box.createVerticalStrut(25));

        // ACTION BUTTONS
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(LIGHT);

        cancelButton = new JButton("CANCEL TICKET");
        styleButton(cancelButton, RED);
        cancelButton.setEnabled(false);

        JButton closeButton = new JButton("CLOSE");
        styleButton(closeButton, NAVY);

        buttonPanel.add(cancelButton);
        buttonPanel.add(closeButton);

        content.add(buttonPanel);

        JLabel footer = new JLabel(
            "RAILCONNECT | Your Journey, Our Priority",
            SwingConstants.CENTER
        );
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setForeground(Color.GRAY);
        footer.setBorder(new EmptyBorder(12, 10, 15, 10));

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(content, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        searchButton.addActionListener(e -> searchReservation());
        cancelButton.addActionListener(e -> cancelReservation());
        closeButton.addActionListener(e -> dispose());

        add(mainPanel);
    }

    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(170, 42));
    }

    private void searchReservation() {

        String pnr = pnrField.getText().trim();

        if (pnr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter a PNR number!");
            return;
        }

        currentPNR = null;
        cancelButton.setEnabled(false);
        detailsArea.setText("Searching for reservation...");

        String sql = "SELECT * FROM reservations WHERE pnr = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, pnr.toUpperCase());

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                currentPNR = result.getString("pnr");

                detailsArea.setText(
                    "PNR: " + currentPNR + "\n\n"
                    + "Passenger Name: " + result.getString("passenger_name") + "\n"
                    + "Train Number: " + result.getInt("train_number") + "\n"
                    + "Train Name: " + result.getString("train_name") + "\n"
                    + "Class: " + result.getString("class_type") + "\n"
                    + "Journey Date: " + result.getString("journey_date") + "\n"
                    + "Source: " + result.getString("source") + "\n"
                    + "Destination: " + result.getString("destination")
                );

                cancelButton.setEnabled(true);

            } else {

                detailsArea.setText("No reservation found for this PNR.");

                JOptionPane.showMessageDialog(this,
                    "Invalid PNR Number!");
            }

        } catch (Exception e) {
            currentPNR = null;
            cancelButton.setEnabled(false);

            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage());
        }
    }

    private void cancelReservation() {

        if (currentPNR == null) {
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to cancel this ticket?",
            "Confirm Cancellation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {

            String sql = "DELETE FROM reservations WHERE pnr = ?";

            try (Connection connection = DBConnection.getConnection();
                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, currentPNR);

                int rows = statement.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(this,
                        "Ticket cancelled successfully!");

                    detailsArea.setText(
                        "This reservation has been cancelled successfully."
                    );

                    currentPNR = null;
                    cancelButton.setEnabled(false);

                } else {
                    currentPNR = null;
                    cancelButton.setEnabled(false);
                    detailsArea.setText("Reservation was not found.");
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                    "Cancellation failed: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new CancellationFrame().setVisible(true)
        );
    }
}
