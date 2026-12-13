package com.trainreservation.ui;

import com.trainreservation.dao.ReservationDAO;
import java.awt.*;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class BookingDetailsFrame extends JFrame {

    private JTextField bookingIdField;
    private JTextArea detailsArea;
    private int userId;

    private final Color NAVY = new Color(20, 40, 63);
    private final Color TEAL = new Color(8, 127, 131);
    private final Color IVORY = new Color(248, 247, 242);
    private final Color GOLD = new Color(214, 168, 92);

    public BookingDetailsFrame(int userId) {

        this.userId = userId;

        setTitle("Booking Details - Online Train Reservation");
        setSize(750, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(IVORY);
        mainPanel.setBorder(new EmptyBorder(22, 25, 22, 25));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(NAVY);
        headerPanel.setBorder(new EmptyBorder(20, 22, 20, 22));

        JLabel titleLabel = new JLabel("BOOKING DETAILS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 25));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel(
            "Search and view your train reservation"
        );
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(220, 225, 230));

        JPanel headingText = new JPanel(new GridLayout(2, 1, 0, 6));
        headingText.setBackground(NAVY);
        headingText.add(titleLabel);
        headingText.add(subtitleLabel);

        headerPanel.add(headingText, BorderLayout.WEST);

        JLabel iconLabel = new JLabel("RAILWAY");
        iconLabel.setFont(new Font("Arial", Font.BOLD, 15));
        iconLabel.setForeground(GOLD);
        headerPanel.add(iconLabel, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(
            FlowLayout.LEFT, 12, 15
        ));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 225, 220)),
            new EmptyBorder(8, 12, 8, 12)
        ));

        JLabel pnrLabel = new JLabel("Enter 10-Digit PNR:");
        pnrLabel.setFont(new Font("Arial", Font.BOLD, 14));
        pnrLabel.setForeground(NAVY);

        bookingIdField = new JTextField(16);
        bookingIdField.setFont(new Font("Arial", Font.PLAIN, 15));
        bookingIdField.setPreferredSize(new Dimension(190, 38));
        bookingIdField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(190, 200, 205)),
            new EmptyBorder(5, 10, 5, 10)
        ));

        JButton searchButton = new JButton("Search Booking");
        styleButton(searchButton);

        searchPanel.add(pnrLabel);
        searchPanel.add(bookingIdField);
        searchPanel.add(searchButton);

        // Details Area
        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        detailsArea.setForeground(NAVY);
        detailsArea.setBackground(Color.WHITE);
        detailsArea.setMargin(new Insets(20, 20, 20, 20));
        detailsArea.setText(
            "Enter your 10-digit PNR above and click Search Booking."
        );

        JScrollPane scrollPane = new JScrollPane(detailsArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(
            new Color(220, 220, 215)
        ));

        JPanel centerPanel = new JPanel(new BorderLayout(0, 15));
        centerPanel.setBackground(IVORY);
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JLabel footerLabel = new JLabel(
            "Online Train Reservation System"
        );
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(Color.GRAY);

        mainPanel.add(footerLabel, BorderLayout.SOUTH);

        add(mainPanel);

        searchButton.addActionListener(e -> searchBooking());

        bookingIdField.addActionListener(e -> searchBooking());
    }

    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(TEAL);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 18, 10, 18));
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

    private void searchBooking() {

        String pnr = bookingIdField.getText().trim();

        if (!pnr.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this,
                "Please enter a valid 10-digit PNR!",
                "Invalid PNR",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            ReservationDAO dao = new ReservationDAO();
            ResultSet rs = dao.getBookingDetails(pnr, userId);

            if (rs != null && rs.next()) {

                detailsArea.setText(
                    "              BOOKING DETAILS\n" +
                    "==========================================\n\n" +
                    "Booking ID       : " + rs.getInt("booking_id") + "\n" +
                    "PNR              : " + rs.getString("pnr") + "\n" +
                    "User ID          : " + rs.getInt("user_id") + "\n\n" +

                    "TRAIN INFORMATION\n" +
                    "------------------------------------------\n" +
                    "Train ID         : " + rs.getInt("train_id") + "\n" +
                    "Train Name       : " + rs.getString("train_name") + "\n" +
                    "Train Number     : " + rs.getString("train_number") + "\n" +
                    "Source           : " + rs.getString("source") + "\n" +
                    "Destination      : " + rs.getString("destination") + "\n\n" +

                    "PASSENGER INFORMATION\n" +
                    "------------------------------------------\n" +
                    "Passenger Name   : " + rs.getString("name") + "\n" +
                    "Age              : " + rs.getInt("age") + "\n" +
                    "Gender           : " + rs.getString("gender") + "\n\n" +

                    "JOURNEY INFORMATION\n" +
                    "------------------------------------------\n" +
                    "Seats            : " + rs.getInt("number_of_seats") + "\n" +
                    "Seat Number      : " + rs.getString("seat_number") + "\n" +
                    "Total Fare       : Rs. " + rs.getDouble("total_fare") + "\n" +
                    "Journey Date     : " + rs.getDate("journey_date") + "\n" +
                    "Booking Date     : " + rs.getTimestamp("booking_date") + "\n" +
                    "Status           : " + rs.getString("status") + "\n"
                );

                rs.close();

            } else {
                detailsArea.setText(
                    "No booking found for this PNR!\n\n" +
                    "Please check your PNR and try again."
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Search Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new BookingDetailsFrame(-1).setVisible(true);
        });
    }
}