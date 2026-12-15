
package com.example;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private final Color NAVY = new Color(16, 42, 67);
    private final Color TEAL = new Color(22, 125, 154);
    private final Color LIGHT = new Color(244, 247, 250);
    private final Color TEXT = new Color(55, 65, 81);

    public DashboardFrame() {

        setTitle("RailConnect | Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(LIGHT);

        // TOP NAVIGATION BAR
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(
            BorderFactory.createEmptyBorder(20, 35, 20, 35)
        );

        JLabel brand = new JLabel("RAILCONNECT");
        brand.setFont(new Font("Arial", Font.BOLD, 24));
        brand.setForeground(Color.WHITE);

        JButton logoutButton = new JButton("LOGOUT");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 12));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setBackground(TEAL);
        logoutButton.setFocusPainted(false);
        logoutButton.setBorderPainted(false);
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        header.add(brand, BorderLayout.WEST);
        header.add(logoutButton, BorderLayout.EAST);

        // CENTER CONTENT
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(LIGHT);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(
            BorderFactory.createEmptyBorder(55, 55, 35, 55)
        );

        JLabel heading = new JLabel("Reservation Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(NAVY);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "Manage your railway journeys in one place."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(heading);
        centerPanel.add(Box.createVerticalStrut(12));
        centerPanel.add(subtitle);
        centerPanel.add(Box.createVerticalStrut(45));

        // ACTION CARDS
        JPanel cardsPanel = new JPanel(new GridLayout(1, 2, 25, 0));
        cardsPanel.setBackground(LIGHT);
        cardsPanel.setMaximumSize(new Dimension(750, 240));
        cardsPanel.setPreferredSize(new Dimension(750, 240));

        JPanel bookCard = createCard(
            "BOOK TICKET",
            "Reserve your seat for your next journey.",
            "BOOK NOW"
        );

        JPanel cancelCard = createCard(
            "CANCEL TICKET",
            "Find and cancel an existing reservation.",
            "CANCEL BOOKING"
        );

        JButton bookButton = (JButton) bookCard.getClientProperty("actionButton");
        JButton cancelButton = (JButton) cancelCard.getClientProperty("actionButton");

        bookButton.addActionListener(e -> {
            new BookingFrame().setVisible(true);
        });

        cancelButton.addActionListener(e -> {
            new CancellationFrame().setVisible(true);
        });

        cardsPanel.add(bookCard);
        cardsPanel.add(cancelCard);

        centerPanel.add(cardsPanel);

        // FOOTER
        JLabel footer = new JLabel(
            "RAILCONNECT  |  Your Journey, Our Priority"
        );
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setForeground(Color.GRAY);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 20, 10)
        );

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JPanel createCard(
        String titleText,
        String descriptionText,
        String buttonText
    ) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(220, 228, 235)
            ),
            BorderFactory.createEmptyBorder(30, 25, 25, 25)
        ));

        JLabel title = new JLabel(titleText);
        title.setFont(new Font("Arial", Font.BOLD, 21));
        title.setForeground(NAVY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel(
            "<html><div style='text-align:center;'>"
            + descriptionText + "</div></html>"
        );
        description.setFont(new Font("Arial", Font.PLAIN, 14));
        description.setForeground(TEXT);
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton actionButton = new JButton(buttonText);
        actionButton.setFont(new Font("Arial", Font.BOLD, 13));
        actionButton.setForeground(Color.WHITE);
        actionButton.setBackground(TEAL);
        actionButton.setFocusPainted(false);
        actionButton.setBorderPainted(false);
        actionButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        actionButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        actionButton.setMaximumSize(new Dimension(220, 42));
        actionButton.setPreferredSize(new Dimension(220, 42));

        card.add(Box.createVerticalGlue());
        card.add(title);
        card.add(Box.createVerticalStrut(18));
        card.add(description);
        card.add(Box.createVerticalStrut(30));
        card.add(actionButton);
        card.add(Box.createVerticalGlue());

        card.putClientProperty("actionButton", actionButton);

        return card;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DashboardFrame().setVisible(true);
        });
    }
}
