
package com.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.UUID;

public class BookingFrame extends JFrame {

    private JTextField passengerField;
    private JTextField trainNumberField;
    private JTextField trainNameField;
    private JTextField dateField;
    private JTextField sourceField;
    private JTextField destinationField;
    private JComboBox<String> classBox;

    private final Color NAVY = new Color(16, 42, 67);
    private final Color TEAL = new Color(22, 125, 154);
    private final Color LIGHT = new Color(244, 247, 250);

    public BookingFrame() {

        setTitle("RailConnect | Book Ticket");
        setSize(850, 720);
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

        JLabel headerText = new JLabel("BOOK YOUR JOURNEY");
        headerText.setFont(new Font("Arial", Font.BOLD, 13));
        headerText.setForeground(new Color(190, 215, 230));

        header.add(brand, BorderLayout.WEST);
        header.add(headerText, BorderLayout.EAST);

        // MAIN CONTENT
        JPanel content = new JPanel();
        content.setBackground(LIGHT);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(25, 55, 25, 55));

        JLabel title = new JLabel("Ticket Reservation");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(NAVY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "Enter passenger and journey details to book your ticket."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(title);
        content.add(Box.createVerticalStrut(8));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(22));

        // FORM PANEL
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 25, 18));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 228, 235)),
            new EmptyBorder(25, 30, 25, 30)
        ));

        passengerField = new JTextField();
        trainNumberField = new JTextField();
        trainNumberField.addFocusListener(new java.awt.event.FocusAdapter() {
    @Override
    public void focusLost(java.awt.event.FocusEvent e) {
        autoFillTrainName();
    }
});
        trainNameField = new JTextField();
        trainNameField.setEditable(false);
        trainNameField.setText("");
        dateField = new JTextField();
        sourceField = new JTextField();
        destinationField = new JTextField();

        classBox = new JComboBox<>(new String[]{
            "Sleeper", "AC 3 Tier", "AC 2 Tier", "AC First Class"
        });

        styleField(passengerField);
        styleField(trainNumberField);
        styleField(trainNameField);
        styleField(dateField);
        styleField(sourceField);
        styleField(destinationField);

        styleComboBox(classBox);

        formPanel.add(createFieldPanel("Passenger Name", passengerField));
        formPanel.add(createFieldPanel("Train Number", trainNumberField));
        formPanel.add(createFieldPanel("Train Name", trainNameField));
        formPanel.add(createFieldPanel("Class Type", classBox));
        formPanel.add(createFieldPanel("Journey Date (YYYY-MM-DD)", dateField));
        formPanel.add(createFieldPanel("Source Station", sourceField));
        formPanel.add(createFieldPanel("Destination Station", destinationField));

        JPanel notePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        notePanel.setBackground(Color.WHITE);
        JLabel note = new JLabel(
            "Note: Enter the journey date in YYYY-MM-DD format."
        );
        note.setFont(new Font("Arial", Font.ITALIC, 12));
        note.setForeground(Color.GRAY);
        notePanel.add(note);

        JPanel formContainer = new JPanel(new BorderLayout());
        formContainer.setBackground(Color.WHITE);
        formContainer.setBorder(BorderFactory.createLineBorder(
            new Color(220, 228, 235)
        ));
        formContainer.add(formPanel, BorderLayout.CENTER);
        formContainer.add(notePanel, BorderLayout.SOUTH);

        content.add(formContainer);
        content.add(Box.createVerticalStrut(25));

        // BUTTONS
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(LIGHT);

        JButton bookButton = new JButton("CONFIRM BOOKING");
        styleButton(bookButton, TEAL);

        JButton closeButton = new JButton("CLOSE");
        styleButton(closeButton, NAVY);

        bookButton.addActionListener(e -> bookTicket());
        closeButton.addActionListener(e -> dispose());

        buttonPanel.add(bookButton);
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

        add(mainPanel);
    }
    private void autoFillTrainName() {

    String trainNumber = trainNumberField.getText().trim();

    switch (trainNumber) {
        case "12727":
            trainNameField.setText("Godavari Express");
            break;

        case "12723":
            trainNameField.setText("Telangana Express");
            break;

        case "12759":
            trainNameField.setText("Charminar Express");
            break;

        case "17015":
            trainNameField.setText("Visakha Express");
            break;

        default:
            trainNameField.setText("Train not found");
            break;
    }
}

    private JPanel createFieldPanel(String labelText, JComponent field) {

        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(NAVY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        field.setPreferredSize(new Dimension(250, 38));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(8));
        panel.add(field);

        return panel;
    }

    private void styleField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBackground(new Color(250, 252, 254));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 220, 230)),
            new EmptyBorder(8, 10, 8, 10)
        ));
    }

    private void styleComboBox(JComboBox<String> box) {

        box.setFont(new Font("Arial", Font.PLAIN, 14));
        box.setBackground(Color.WHITE);
        box.setBorder(BorderFactory.createLineBorder(
            new Color(210, 220, 230)
        ));
    }

    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(190, 45));
    }

    private void bookTicket() {

        String passenger = passengerField.getText().trim();
        String trainNumber = trainNumberField.getText().trim();
        String trainName = trainNameField.getText().trim();
        String journeyDate = dateField.getText().trim();
        String source = sourceField.getText().trim();
        String destination = destinationField.getText().trim();
        String classType = (String) classBox.getSelectedItem();

        if (passenger.isEmpty() || trainNumber.isEmpty()
                || trainName.isEmpty() || journeyDate.isEmpty()
                || source.isEmpty() || destination.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Please fill all fields!");
            return;
        }

        if (!trainNumber.matches("\\d+")) {
            JOptionPane.showMessageDialog(this,
                "Train number must contain digits only!");
            return;
        }
        if (trainName.equals("Train not found")) {
    JOptionPane.showMessageDialog(this,
        "Please enter a valid train number!");
    return;
}

        if (!journeyDate.matches("\\d{4}-\\d{2}-\\d{2}")) {
            JOptionPane.showMessageDialog(this,
                "Enter date in YYYY-MM-DD format!");
            return;
        }

        try {
            java.time.LocalDate.parse(journeyDate);

            if (source.equalsIgnoreCase(destination)) {
                JOptionPane.showMessageDialog(this,
                    "Source and destination cannot be the same!");
                return;
            }

        } catch (java.time.DateTimeException e) {
            JOptionPane.showMessageDialog(this,
                "Enter a valid journey date!");
            return;
        }

        String pnr = UUID.randomUUID()
                         .toString()
                         .replace("-", "")
                         .substring(0, 10)
                         .toUpperCase();

        String sql = """
            INSERT INTO reservations
            (pnr, passenger_name, train_number, train_name,
             class_type, journey_date, source, destination)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, pnr);
            statement.setString(2, passenger);
            statement.setInt(3, Integer.parseInt(trainNumber));
            statement.setString(4, trainName);
            statement.setString(5, classType);
            statement.setString(6, journeyDate);
            statement.setString(7, source);
            statement.setString(8, destination);

            statement.executeUpdate();

            JOptionPane.showMessageDialog(this,
                "TICKET BOOKED SUCCESSFULLY!\n\n"
                + "PNR: " + pnr
                + "\nPassenger: " + passenger
                + "\nTrain: " + trainName
                + "\nJourney Date: " + journeyDate
                + "\nFrom: " + source
                + "\nTo: " + destination);

            dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Booking failed: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new BookingFrame().setVisible(true)
        );
    }
}