package com.trainreservation.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.*;
import com.trainreservation.db.DBConnection;

public class ReportsFrame extends JFrame {

    private JLabel trainsLabel;
    private JLabel usersLabel;
    private JLabel bookingsLabel;
    private JLabel confirmedLabel;
    private JLabel cancelledLabel;
    private JLabel revenueLabel;

    private final Color NAVY = new Color(20, 40, 63);
    private final Color TEAL = new Color(8, 127, 131);
    private final Color IVORY = new Color(248, 247, 242);
    private final Color GOLD = new Color(214, 168, 92);

    public ReportsFrame() {

        setTitle("Admin Reports");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(18, 18));
        mainPanel.setBackground(IVORY);
        mainPanel.setBorder(new EmptyBorder(22, 22, 22, 22));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(NAVY);
        headerPanel.setBorder(new EmptyBorder(20, 24, 20, 24));

        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 0, 6));
        headingPanel.setBackground(NAVY);

        JLabel title = new JLabel("SYSTEM REPORTS");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Overview of railway reservation system performance"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(new Color(220, 225, 230));

        headingPanel.add(title);
        headingPanel.add(subtitle);

        JLabel brandLabel = new JLabel("ADMIN PANEL");
        brandLabel.setFont(new Font("Arial", Font.BOLD, 15));
        brandLabel.setForeground(GOLD);

        headerPanel.add(headingPanel, BorderLayout.WEST);
        headerPanel.add(brandLabel, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Report Cards
        JPanel reportPanel = new JPanel(new GridLayout(3, 2, 18, 18));
        reportPanel.setBackground(IVORY);

        trainsLabel = createLabel();
        usersLabel = createLabel();
        bookingsLabel = createLabel();
        confirmedLabel = createLabel();
        cancelledLabel = createLabel();
        revenueLabel = createLabel();

        reportPanel.add(createReportCard(
            "TOTAL TRAINS", trainsLabel, "TRAIN"
        ));

        reportPanel.add(createReportCard(
            "TOTAL USERS", usersLabel, "USERS"
        ));

        reportPanel.add(createReportCard(
            "TOTAL BOOKINGS", bookingsLabel, "BOOKINGS"
        ));

        reportPanel.add(createReportCard(
            "CONFIRMED BOOKINGS", confirmedLabel, "CONFIRMED"
        ));

        reportPanel.add(createReportCard(
            "CANCELLED BOOKINGS", cancelledLabel, "CANCELLED"
        ));

        reportPanel.add(createReportCard(
            "TOTAL REVENUE", revenueLabel, "REVENUE"
        ));

        mainPanel.add(reportPanel, BorderLayout.CENTER);

        // Buttons
        JButton refreshButton = new JButton("Refresh Reports");
        JButton closeButton = new JButton("Close");

        styleButton(refreshButton);
        styleButton(closeButton);

        refreshButton.addActionListener(e -> loadReports());
        closeButton.addActionListener(e -> dispose());

        JPanel buttonPanel = new JPanel(new FlowLayout(
            FlowLayout.RIGHT, 12, 8
        ));
        buttonPanel.setBackground(IVORY);

        buttonPanel.add(refreshButton);
        buttonPanel.add(closeButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loadReports();
    }

    private JLabel createLabel() {

        JLabel label = new JLabel("Loading...", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 25));
        label.setForeground(NAVY);

        return label;
    }

    private JPanel createReportCard(
        String heading, JLabel valueLabel, String category) {

        JPanel card = new JPanel(new BorderLayout(8, 12));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(215, 220, 215), 1
            ),
            new EmptyBorder(18, 20, 18, 20)
        ));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);

        JLabel headingLabel = new JLabel(heading);
        headingLabel.setFont(new Font("Arial", Font.BOLD, 13));
        headingLabel.setForeground(TEAL);

        JLabel categoryLabel = new JLabel(category);
        categoryLabel.setFont(new Font("Arial", Font.BOLD, 11));
        categoryLabel.setForeground(GOLD);

        topPanel.add(headingLabel, BorderLayout.WEST);
        topPanel.add(categoryLabel, BorderLayout.EAST);

        JPanel valuePanel = new JPanel(new BorderLayout());
        valuePanel.setBackground(Color.WHITE);
        valuePanel.add(valueLabel, BorderLayout.CENTER);

        JPanel bottomLine = new JPanel();
        bottomLine.setBackground(TEAL);
        bottomLine.setPreferredSize(new Dimension(10, 4));

        card.add(topPanel, BorderLayout.NORTH);
        card.add(valuePanel, BorderLayout.CENTER);
        card.add(bottomLine, BorderLayout.SOUTH);

        return card;
    }

    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(TEAL);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(11, 20, 11, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(NAVY);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(TEAL);
            }
        });
    }

    private void loadReports() {

        String sql = "SELECT "
                + "(SELECT COUNT(*) FROM trains) AS total_trains, "
                + "(SELECT COUNT(*) FROM users) AS total_users, "
                + "(SELECT COUNT(*) FROM bookings) AS total_bookings, "
                + "(SELECT COUNT(*) FROM bookings WHERE status='confirmed') AS confirmed, "
                + "(SELECT COUNT(*) FROM bookings WHERE status='cancelled') AS cancelled, "
                + "(SELECT COALESCE(SUM(total_fare), 0) FROM bookings WHERE status='confirmed') AS revenue";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                trainsLabel.setText(
                    String.valueOf(rs.getInt("total_trains"))
                );

                usersLabel.setText(
                    String.valueOf(rs.getInt("total_users"))
                );

                bookingsLabel.setText(
                    String.valueOf(rs.getInt("total_bookings"))
                );

                confirmedLabel.setText(
                    String.valueOf(rs.getInt("confirmed"))
                );

                cancelledLabel.setText(
                    String.valueOf(rs.getInt("cancelled"))
                );

                revenueLabel.setText(
                    "₹ " + String.format("%.2f", rs.getDouble("revenue"))
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load reports: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }
}