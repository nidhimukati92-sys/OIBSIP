package com.trainreservation.ui;

import com.trainreservation.dao.ReservationDAO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class CancellationFrame extends JFrame {

    private JTextField bookingIdField;
    private int userId;

    private final Color NAVY = new Color(20, 40, 63);
    private final Color TEAL = new Color(8, 127, 131);
    private final Color IVORY = new Color(248, 247, 242);
    private final Color GOLD = new Color(214, 168, 92);

    public CancellationFrame(int userId) {

        this.userId = userId;

        setTitle("Ticket Cancellation");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(IVORY);
        mainPanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        // Header
        JPanel headerPanel = new JPanel(new GridLayout(2, 1, 0, 7));
        headerPanel.setBackground(NAVY);
        headerPanel.setBorder(new EmptyBorder(20, 22, 20, 22));

        JLabel titleLabel = new JLabel("TICKET CANCELLATION");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel(
            "Manage your train reservation cancellation"
        );
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(220, 225, 230));

        headerPanel.add(titleLabel);
        headerPanel.add(subtitleLabel);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Center Panel
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 225, 220)),
            new EmptyBorder(25, 25, 25, 25)
        ));

        JLabel instructionLabel = new JLabel("Enter Your Booking ID");
        instructionLabel.setFont(new Font("Arial", Font.BOLD, 17));
        instructionLabel.setForeground(NAVY);
        instructionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        bookingIdField = new JTextField();
        bookingIdField.setFont(new Font("Arial", Font.PLAIN, 16));
        bookingIdField.setMaximumSize(new Dimension(350, 42));
        bookingIdField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(190, 200, 205)),
            new EmptyBorder(8, 12, 8, 12)
        ));

        bookingIdField.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel warningLabel = new JLabel(
            "Please verify your booking before cancellation."
        );
        warningLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        warningLabel.setForeground(new Color(130, 100, 70));
        warningLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton cancelButton = new JButton("Cancel Ticket");
        styleButton(cancelButton);
        cancelButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(instructionLabel);
        centerPanel.add(Box.createVerticalStrut(18));
        centerPanel.add(bookingIdField);
        centerPanel.add(Box.createVerticalStrut(12));
        centerPanel.add(warningLabel);
        centerPanel.add(Box.createVerticalStrut(22));
        centerPanel.add(cancelButton);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JLabel footerLabel = new JLabel(
            "Online Train Reservation System"
        );
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(Color.GRAY);

        mainPanel.add(footerLabel, BorderLayout.SOUTH);

        add(mainPanel);

        cancelButton.addActionListener(e -> cancelTicket());
        bookingIdField.addActionListener(e -> cancelTicket());
    }

    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(TEAL);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 25, 12, 25));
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

    private void cancelTicket() {

        String input = bookingIdField.getText().trim();

        if (!input.matches("\\d+")) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid numeric Booking ID!",
                "Invalid Booking ID",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            int bookingId = Integer.parseInt(input);

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel this ticket?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (choice == JOptionPane.YES_OPTION) {

                ReservationDAO dao = new ReservationDAO();

                boolean result = dao.cancelTicket(bookingId, userId);

                if (result) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Ticket Cancelled Successfully!",
                        "Cancellation Successful",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    bookingIdField.setText("");

                } else {
                    JOptionPane.showMessageDialog(
                        this,
                        "Invalid Booking ID or Ticket Already Cancelled!",
                        "Cancellation Failed",
                        JOptionPane.WARNING_MESSAGE
                    );
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Booking ID is too large!",
                "Invalid Booking ID",
                JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Error: " + e.getMessage(),
                "Cancellation Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new CancellationFrame(-1).setVisible(true)
        );
    }
}