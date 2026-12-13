package com.trainreservation.ui;

import javax.swing.*;
import java.awt.*;

public class AdminDashboardFrame extends JFrame {

    private final Color NAVY = new Color(20, 40, 63);
    private final Color TEAL = new Color(8, 127, 131);
    private final Color IVORY = new Color(248, 247, 242);
    private final Color GOLD = new Color(214, 168, 92);

    public AdminDashboardFrame() {

        setTitle("Admin Dashboard");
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
            "<html><center>ADMIN<br>CONTROL<br>PANEL</center></html>"
        );
        heading.setFont(new Font("SansSerif", Font.BOLD, 27));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel(
            "<html><center>Manage railway operations<br>"
            + "and system activities.</center></html>"
        );
        description.setFont(new Font("SansSerif", Font.PLAIN, 14));
        description.setForeground(new Color(220, 225, 230));
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel adminLabel = new JLabel("ADMINISTRATOR");
        adminLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        adminLabel.setForeground(GOLD);
        adminLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(logo);
        leftPanel.add(Box.createVerticalStrut(40));
        leftPanel.add(heading);
        leftPanel.add(Box.createVerticalStrut(25));
        leftPanel.add(description);
        leftPanel.add(Box.createVerticalStrut(45));
        leftPanel.add(adminLabel);
        leftPanel.add(Box.createVerticalGlue());

        // RIGHT CONTENT PANEL
        JPanel rightPanel = new JPanel(new BorderLayout(15, 25));
        rightPanel.setBackground(IVORY);
        rightPanel.setBorder(
            BorderFactory.createEmptyBorder(45, 40, 35, 40)
        );

        JLabel title = new JLabel("Admin Dashboard");
        title.setFont(new Font("SansSerif", Font.BOLD, 27));
        title.setForeground(NAVY);

        JLabel subtitle = new JLabel(
            "Select an option to manage the reservation system."
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setBackground(IVORY);
        headingPanel.add(title);
        headingPanel.add(Box.createVerticalStrut(8));
        headingPanel.add(subtitle);

        // ADMIN BUTTONS
        JPanel menuPanel = new JPanel(new GridLayout(3, 2, 18, 18));
        menuPanel.setBackground(IVORY);

        JButton manageTrains = new JButton("Manage Trains");
        JButton viewBookings = new JButton("View All Bookings");
        JButton manageUsers = new JButton("Manage Users");
        JButton reports = new JButton("Reports");
        JButton logout = new JButton("Logout");

        JButton[] buttons = {
            manageTrains, viewBookings, manageUsers, reports, logout
        };

        for (int i = 0; i < buttons.length; i++) {
            Color buttonColor = (i == 4) ? NAVY : TEAL;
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

        manageTrains.addActionListener(e ->
            new ManageTrainsFrame().setVisible(true)
        );

        viewBookings.addActionListener(e ->
            new ViewAllBookingsFrame().setVisible(true)
        );

        manageUsers.addActionListener(e ->
            new ManageUsersFrame().setVisible(true)
        );

        reports.addActionListener(e ->
            new ReportsFrame().setVisible(true)
        );

        logout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }

    private void styleButton(JButton button, Color color) {

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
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
}