package com.trainreservation.ui;

import com.trainreservation.dao.TrainDAO;
import com.trainreservation.model.Train;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class SearchTrainsFrame extends JFrame {

    private JTextField sourceField;
    private JTextField destinationField;
    private DefaultTableModel model;

    private final Color NAVY = new Color(20, 40, 63);
    private final Color TEAL = new Color(8, 127, 131);
    private final Color IVORY = new Color(248, 247, 242);
    private final Color GOLD = new Color(214, 168, 92);

    public SearchTrainsFrame() {

        setTitle("Search Trains");
        setSize(1100, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(IVORY);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(NAVY);
        headerPanel.setBorder(new EmptyBorder(18, 22, 18, 22));

        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 0, 6));
        headingPanel.setBackground(NAVY);

        JLabel titleLabel = new JLabel("SEARCH TRAINS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel(
            "Find trains between your source and destination"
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

        // Search Panel
        JPanel searchPanel = new JPanel(new GridBagLayout());
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 225, 220)),
            new EmptyBorder(18, 20, 18, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 10, 7, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel sourceLabel = new JLabel("Source");
        sourceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        sourceLabel.setForeground(NAVY);

        JLabel destinationLabel = new JLabel("Destination");
        destinationLabel.setFont(new Font("Arial", Font.BOLD, 14));
        destinationLabel.setForeground(NAVY);

        sourceField = createTextField();
        destinationField = createTextField();

        JButton searchButton = new JButton("Search Trains");
        styleButton(searchButton);

        gbc.gridx = 0;
        gbc.gridy = 0;
        searchPanel.add(sourceLabel, gbc);

        gbc.gridx = 1;
        searchPanel.add(destinationLabel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        searchPanel.add(sourceField, gbc);

        gbc.gridx = 1;
        searchPanel.add(destinationField, gbc);

        gbc.gridx = 2;
        gbc.gridy = 1;
        searchPanel.add(searchButton, gbc);

        // Table
        String[] columns = {
            "Train ID", "Train Number", "Train Name",
            "Source", "Destination", "Departure",
            "Arrival", "Available Seats", "Fare Per Seat"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);

        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(36);
        table.setForeground(NAVY);
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(225, 225, 220));
        table.setSelectionBackground(new Color(210, 235, 232));
        table.setSelectionForeground(NAVY);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 13));
        tableHeader.setBackground(NAVY);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setPreferredSize(new Dimension(100, 42));
        tableHeader.setReorderingAllowed(false);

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

        int[] widths = {
            80, 120, 160, 130, 130, 110, 110, 130, 120
        };

        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(
            new Color(220, 220, 215)
        ));
        scrollPane.getViewport().setBackground(Color.WHITE);

        // Center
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

        searchButton.addActionListener(e -> searchTrains());

        sourceField.addActionListener(e -> searchTrains());
        destinationField.addActionListener(e -> searchTrains());
    }

    private JTextField createTextField() {

        JTextField field = new JTextField(15);
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(190, 38));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(190, 200, 205)),
            new EmptyBorder(5, 10, 5, 10)
        ));

        return field;
    }

    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(TEAL);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(11, 18, 11, 18));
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

    private void searchTrains() {

        String source = sourceField.getText().trim();
        String destination = destinationField.getText().trim();

        if (source.isEmpty() || destination.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter source and destination.",
                "Missing Information",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        model.setRowCount(0);

        try {

            TrainDAO dao = new TrainDAO();
            List<Train> trains = dao.searchTrains(source, destination);

            if (trains == null) {
                trains = new ArrayList<>();
            }

            for (Train train : trains) {

                model.addRow(new Object[]{
                    train.getTrainId(),
                    train.getTrainNumber(),
                    train.getTrainName(),
                    train.getSource(),
                    train.getDestination(),
                    train.getDepartureTime(),
                    train.getArrivalTime(),
                    train.getAvailableSeats(),
                    train.getFarePerSeat()
                });
            }

            if (model.getRowCount() == 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "No trains found for this route.",
                    "Search Results",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Error searching trains: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}