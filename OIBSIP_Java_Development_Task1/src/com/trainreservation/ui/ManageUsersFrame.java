package com.trainreservation.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.*;
import com.trainreservation.db.DBConnection;

public class ManageUsersFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private JTextField searchField;

    private final Color NAVY = new Color(20, 40, 63);
    private final Color TEAL = new Color(8, 127, 131);
    private final Color IVORY = new Color(248, 247, 242);
    private final Color GOLD = new Color(214, 168, 92);

    public ManageUsersFrame() {

        setTitle("Manage Users - Admin");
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

        JLabel title = new JLabel("MANAGE USERS");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "View and search registered railway system users"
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

        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(
            FlowLayout.LEFT, 12, 12
        ));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(210, 215, 215)),
                " Search Users "
            ),
            new EmptyBorder(8, 10, 8, 10)
        ));

        JLabel searchLabel = new JLabel("Name / Username:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 13));
        searchLabel.setForeground(NAVY);

        searchField = new JTextField(22);
        searchField.setFont(new Font("Arial", Font.PLAIN, 13));
        searchField.setPreferredSize(new Dimension(220, 36));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(190, 200, 205)),
            new EmptyBorder(5, 8, 5, 8)
        ));

        JButton searchButton = new JButton("Search");
        JButton refreshButton = new JButton("Refresh");
        JButton closeButton = new JButton("Close");

        styleButton(searchButton);
        styleButton(refreshButton);
        styleButton(closeButton);

        searchButton.addActionListener(e -> searchUsers());
        refreshButton.addActionListener(e -> {
            searchField.setText("");
            loadUsers("");
        });
        closeButton.addActionListener(e -> dispose());

        searchField.addActionListener(e -> searchUsers());

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        // Table Model
        String[] columns = {
            "User ID", "Username", "Full Name",
            "Email", "Phone", "Role"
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

        int[] widths = {90, 150, 180, 230, 140, 110};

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
            " Registered Users "
        ));
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Center Layout
        JPanel centerPanel = new JPanel(new BorderLayout(0, 12));
        centerPanel.setBackground(IVORY);
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(tablePanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(IVORY);

        JLabel footerLabel = new JLabel(
            "Online Train Reservation System | Admin"
        );
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(Color.GRAY);

        JPanel closePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        closePanel.setBackground(IVORY);
        closePanel.add(closeButton);

        bottomPanel.add(footerLabel, BorderLayout.WEST);
        bottomPanel.add(closePanel, BorderLayout.EAST);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loadUsers("");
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

    private void loadUsers(String search) {

        model.setRowCount(0);

        String sql = "SELECT user_id, username, full_name, "
                   + "email, phone, role FROM users "
                   + "WHERE username LIKE ? OR full_name LIKE ? "
                   + "ORDER BY user_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + search + "%");
            ps.setString(2, "%" + search + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    model.addRow(new Object[] {
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("role")
                    });
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load users: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    private void searchUsers() {
        loadUsers(searchField.getText().trim());
    }
}