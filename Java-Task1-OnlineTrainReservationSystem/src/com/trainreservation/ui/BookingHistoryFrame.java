package com.trainreservation.ui;

import com.trainreservation.dao.ReservationDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.ResultSet;

public class BookingHistoryFrame extends JFrame {

    private final Color NAVY = new Color(20, 40, 63);
    private final Color TEAL = new Color(8, 127, 131);
    private final Color IVORY = new Color(248, 247, 242);
    private final Color GOLD = new Color(214, 168, 92);

    public BookingHistoryFrame(int userId) {

        setTitle("My Booking History");
        setSize(1100, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(IVORY);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(
            20, 20, 20, 20
        ));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(NAVY);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(
            18, 22, 18, 22
        ));

        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 0, 6));
        headingPanel.setBackground(NAVY);

        JLabel titleLabel = new JLabel("MY BOOKING HISTORY");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel(
            "View all your train reservations in one place"
        );
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(220, 225, 230));

        headingPanel.add(titleLabel);
        headingPanel.add(subtitleLabel);

        headerPanel.add(headingPanel, BorderLayout.WEST);

        JLabel brandLabel = new JLabel("RAILWAY");
        brandLabel.setFont(new Font("Arial", Font.BOLD, 16));
        brandLabel.setForeground(GOLD);

        headerPanel.add(brandLabel, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Table Columns
        String[] columns = {
            "Booking ID", "PNR", "User ID", "Train Name",
            "Train Number", "Source", "Destination",
            "Journey Date", "Seats", "Total Fare", "Status"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);

        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(34);
        table.setForeground(NAVY);
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(225, 225, 220));
        table.setSelectionBackground(new Color(210, 235, 232));
        table.setSelectionForeground(NAVY);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        // Table Header Styling
        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 13));
        tableHeader.setBackground(NAVY);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setPreferredSize(new Dimension(100, 42));
        tableHeader.setReorderingAllowed(false);

        // Alternating Row Colors
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {

                Component component = super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column
                );

                if (!isSelected) {
                    component.setBackground(
                        row % 2 == 0 ? Color.WHITE : IVORY
                    );
                }

                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));

                return component;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        // Column Widths
        int[] widths = {
            90, 120, 80, 160, 110, 130,
            130, 110, 65, 100, 110
        };

        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(
            new Color(220, 220, 215)
        ));
        scrollPane.getViewport().setBackground(Color.WHITE);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Footer
        JLabel footerLabel = new JLabel(
            "Online Train Reservation System"
        );
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(Color.GRAY);

        mainPanel.add(footerLabel, BorderLayout.SOUTH);

        add(mainPanel);

        // Load Booking History
        if (userId <= 0) {

            JOptionPane.showMessageDialog(
                this,
                "Please login as a customer first.",
                "Login Required",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            ReservationDAO dao = new ReservationDAO();
            ResultSet rs = dao.getBookingHistory(userId);

            if (rs != null) {

                while (rs.next()) {

                    model.addRow(new Object[]{
                        rs.getInt("booking_id"),
                        rs.getString("pnr"),
                        rs.getInt("user_id"),
                        rs.getString("train_name"),
                        rs.getString("train_number"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getDate("journey_date"),
                        rs.getInt("number_of_seats"),
                        rs.getDouble("total_fare"),
                        rs.getString("status")
                    });
                }

                rs.getStatement().getConnection().close();
            }

            if (model.getRowCount() == 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "No booking history found.",
                    "Booking History",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Error loading booking history: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}