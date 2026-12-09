package com.trainreservation.ui;

import javax.swing.*;
import java.awt.*;

public class MainMenuFrame extends JFrame {

    private int userId;

    private final Color NAVY = new Color(20, 40, 63);
    private final Color TEAL = new Color(8, 127, 131);
    private final Color IVORY = new Color(248, 247, 242);
    private final Color GOLD = new Color(214, 168, 92);

    public MainMenuFrame(int userId) {

        this.userId = userId;

        setTitle("Train Reservation System - Main Menu");
        setSize(950, 600);
        setMinimumSize(new Dimension(800, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(IVORY);

        // LEFT BRANDING PANEL
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(NAVY);
        leftPanel.setPreferredSize(new Dimension(270, 600));
        leftPanel.setBorder(
            BorderFactory.createEmptyBorder(45, 25, 45, 25)
        );

        JLabel logo = new JLabel("RAILWAY");
        logo.setFont(new Font("SansSerif", Font.BOLD, 18));
        logo.setForeground(GOLD);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel heading = new JLabel(
            "<html><center>TRAIN<br>RESERVATION<br>SYSTEM</center></html>"
        );
        heading.setFont(new Font("SansSerif", Font.BOLD, 25));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel(
            "<html><center>Manage your journey<br>"
            + "with ease and comfort.</center></html>"
        );
        description.setFont(new Font("SansSerif", Font.PLAIN, 14));
        description.setForeground(new Color(220, 225, 230));
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel userLabel = new JLabel("CUSTOMER DASHBOARD");
        userLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        userLabel.setForeground(GOLD);
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(logo);
        leftPanel.add(Box.createVerticalStrut(40));
        leftPanel.add(heading);
        leftPanel.add(Box.createVerticalStrut(25));
        leftPanel.add(description);
        leftPanel.add(Box.createVerticalStrut(45));
        leftPanel.add(userLabel);
        leftPanel.add(Box.createVerticalGlue());

        // RIGHT CONTENT PANEL
        JPanel rightPanel = new JPanel(new BorderLayout(15, 25));
        rightPanel.setBackground(IVORY);
        rightPanel.setBorder(
            BorderFactory.createEmptyBorder(40, 35, 35, 35)
        );

        JLabel title = new JLabel("Welcome to Your Dashboard");
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(NAVY);

        JLabel subtitle = new JLabel(
            "Choose an option to manage your train journey."
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setBackground(IVORY);
        headingPanel.add(title);
        headingPanel.add(Box.createVerticalStrut(8));
        headingPanel.add(subtitle);

        // MENU BUTTONS
        JPanel menuPanel = new JPanel(new GridLayout(4, 2, 15, 15));
        menuPanel.setBackground(IVORY);

        JButton bookButton = new JButton("Book Ticket");
        JButton searchButton = new JButton("Search Booking");
        JButton cancelButton = new JButton("Cancel Ticket");
        JButton historyButton = new JButton("Booking History");
        JButton trainsButton = new JButton("View Available Trains");
        JButton routeSearchButton = new JButton("Search Trains by Route");
        JButton exitButton = new JButton("Exit");
        JButton logoutButton = new JButton("Logout");

        JButton[] buttons = {
            bookButton, searchButton, cancelButton, historyButton,
            trainsButton, routeSearchButton, exitButton, logoutButton
        };

        for (int i = 0; i < buttons.length; i++) {
            Color buttonColor = (i == 6 || i == 7) ? NAVY : TEAL;
            styleButton(buttons[i], buttonColor);
            menuPanel.add(buttons[i]);
        }

        rightPanel.add(headingPanel, BorderLayout.NORTH);
        rightPanel.add(menuPanel, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "YOUR JOURNEY, OUR PRIORITY",
            SwingConstants.CENTER
        );
        footer.setFont(new Font("SansSerif", Font.BOLD, 11));
        footer.setForeground(TEAL);

        rightPanel.add(footer, BorderLayout.SOUTH);

        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);

        // BUTTON ACTIONS

        bookButton.addActionListener(e ->
            new ReservationFrame(userId).setVisible(true)
        );

        searchButton.addActionListener(e ->
            new BookingDetailsFrame(userId).setVisible(true)
        );

        cancelButton.addActionListener(e ->
            new CancellationFrame(userId).setVisible(true)
        );

        historyButton.addActionListener(e ->
            new BookingHistoryFrame(userId).setVisible(true)
        );

        trainsButton.addActionListener(e ->
            new ViewAvailableTrainsFrame().setVisible(true)
        );

        routeSearchButton.addActionListener(e ->
            new SearchTrainsFrame().setVisible(true)
        );

        logoutButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        exitButton.addActionListener(e -> System.exit(0));
    }

    private void styleButton(JButton button, Color color) {

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(
                    color.equals(TEAL)
                    ? new Color(5, 100, 105)
                    : new Color(35, 60, 85)
                );
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(color);
            }
        });
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new MainMenuFrame(-1).setVisible(true)
        );
    }
}