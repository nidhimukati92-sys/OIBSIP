package com.trainreservation.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.*;
import com.trainreservation.db.DBConnection;

public class ViewAllBookingsFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    private final Color NAVY = new Color(20, 40, 63);
    private final Color TEAL = new Color(8, 127, 131);
    private final Color IVORY = new Color(248, 247, 242);
    private final Color GOLD = new Color(214, 168, 92);

    public ViewAllBookingsFrame() {

        setTitle("All Train Bookings - Admin");
        setSize(1100, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(IVORY);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(NAVY);
        headerPanel.setBorder(new EmptyBorder(18, 22, 18, 22));

        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 0, 6));
        headingPanel.setBackground(NAVY);

        JLabel title = new JLabel("ALL TRAIN BOOKINGS");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "View and monitor all customer reservations"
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

        // Table Model
        String[] columns = {
            "Booking ID", "User ID", "Train ID",
            "Seats", "Total Fare", "Journey Date", "Status"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(35);
        table.setForeground(NAVY);
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(225, 225, 220));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(new Color(210, 235, 232));
        table.setSelectionForeground(NAVY);

        // Table Header
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 13));
        tableHeader.setBackground(NAVY);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setPreferredSize(new Dimension(100, 42));
        tableHeader.setReorderingAllowed(false);

        // Alternating Row Colors
        DefaultTableCellRenderer renderer =
            new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {

                Component component =
                    super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column
                    );

                if (!isSelected) {
                    component.setBackground(
                        row % 2 == 0 ? Color.WHITE : IVORY
                    );
                }

                setBorder(new EmptyBorder(0, 10, 0, 10));

                return component;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i)
                .setCellRenderer(renderer);
        }

        int[] widths = {120, 110, 110, 100, 140, 170, 130};

        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i)
                .setPreferredWidth(widths[i]);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(
            new Color(220, 220, 215)
        ));
        scrollPane.getViewport().setBackground(Color.WHITE);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(IVORY);
        tablePanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(210, 215, 215)),
            " Booking Records "
        ));
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(tablePanel, BorderLayout.CENTER);

        // Buttons
        JButton refreshButton = new JButton("Refresh Bookings");
        JButton closeButton = new JButton("Close");

        styleButton(refreshButton);
        styleButton(closeButton);

        refreshButton.addActionListener(e -> loadBookings());
        closeButton.addActionListener(e -> dispose());

        JPanel buttonPanel = new JPanel(new FlowLayout(
            FlowLayout.RIGHT, 12, 8
        ));
        buttonPanel.setBackground(IVORY);

        buttonPanel.add(refreshButton);
        buttonPanel.add(closeButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loadBookings();
    }

    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 13));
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

    private void loadBookings() {

        model.setRowCount(0);

        String sql = "SELECT booking_id, user_id, train_id, "
                   + "number_of_seats, total_fare, journey_date, status "
                   + "FROM bookings ORDER BY booking_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                model.addRow(new Object[] {
                    rs.getInt("booking_id"),
                    rs.getInt("user_id"),
                    rs.getInt("train_id"),
                    rs.getInt("number_of_seats"),
                    rs.getDouble("total_fare"),
                    rs.getDate("journey_date"),
                    rs.getString("status")
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load bookings: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }
}