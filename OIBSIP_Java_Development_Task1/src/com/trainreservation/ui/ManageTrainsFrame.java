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

public class ManageTrainsFrame extends JFrame {

    private JTextField numberField, nameField, sourceField,
            destinationField, departureField, arrivalField,
            totalSeatsField, availableSeatsField, fareField;

    private JTable table;
    private DefaultTableModel model;
    private int selectedTrainId = -1;

    private TrainDAO dao = new TrainDAO();

    private final Color NAVY = new Color(20, 40, 63);
    private final Color TEAL = new Color(8, 127, 131);
    private final Color IVORY = new Color(248, 247, 242);
    private final Color GOLD = new Color(214, 168, 92);

    public ManageTrainsFrame() {

        setTitle("Manage Trains - Admin");
        setSize(1150, 750);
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

        JLabel titleLabel = new JLabel("MANAGE TRAINS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel(
            "Add, update and manage railway train information"
        );
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(220, 225, 230));

        headingPanel.add(titleLabel);
        headingPanel.add(subtitleLabel);

        headerPanel.add(headingPanel, BorderLayout.WEST);

        JLabel brandLabel = new JLabel("ADMIN PANEL");
        brandLabel.setFont(new Font("Arial", Font.BOLD, 15));
        brandLabel.setForeground(GOLD);

        headerPanel.add(brandLabel, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Form
        JPanel formPanel = new JPanel(new GridLayout(5, 4, 12, 12));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(210, 215, 215)),
                " Train Information "
            ),
            new EmptyBorder(15, 15, 15, 15)
        ));

        numberField = createTextField();
        nameField = createTextField();
        sourceField = createTextField();
        destinationField = createTextField();
        departureField = createTextField();
        arrivalField = createTextField();
        totalSeatsField = createTextField();
        availableSeatsField = createTextField();
        fareField = createTextField();

        addFormField(formPanel, "Train Number:", numberField);
        addFormField(formPanel, "Train Name:", nameField);

        addFormField(formPanel, "Source:", sourceField);
        addFormField(formPanel, "Destination:", destinationField);

        addFormField(formPanel, "Departure Time:", departureField);
        addFormField(formPanel, "Arrival Time:", arrivalField);

        addFormField(formPanel, "Total Seats:", totalSeatsField);
        addFormField(formPanel, "Available Seats:", availableSeatsField);

        addFormField(formPanel, "Fare Per Seat:", fareField);

        // Buttons
        JButton addButton = new JButton("Add Train");
        JButton updateButton = new JButton("Update Train");
        JButton deleteButton = new JButton("Delete Train");
        JButton clearButton = new JButton("Clear");
        JButton refreshButton = new JButton("Refresh");

        styleButton(addButton);
        styleButton(updateButton);
        styleButton(deleteButton);
        styleButton(clearButton);
        styleButton(refreshButton);

        JPanel buttonPanel = new JPanel(new FlowLayout(
            FlowLayout.CENTER, 12, 12
        ));
        buttonPanel.setBackground(IVORY);

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        JPanel topPanel = new JPanel(new BorderLayout(10, 12));
        topPanel.setBackground(IVORY);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Table
        model = new DefaultTableModel(
            new String[]{
                "ID", "Train No.", "Name", "Source",
                "Destination", "Departure", "Arrival",
                "Total Seats", "Available", "Fare Per Seat"
            }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(32);
        table.setForeground(NAVY);
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(225, 225, 220));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(new Color(210, 235, 232));
        table.setSelectionForeground(NAVY);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 13));
        tableHeader.setBackground(NAVY);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setPreferredSize(new Dimension(100, 40));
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

                setBorder(new EmptyBorder(0, 8, 0, 8));

                return component;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        int[] widths = {
            55, 100, 140, 110, 110,
            100, 100, 100, 100, 110
        };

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
            " Train Records "
        ));
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Combine Panels
        JPanel centerPanel = new JPanel(new BorderLayout(0, 12));
        centerPanel.setBackground(IVORY);
        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(tablePanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JLabel footerLabel = new JLabel(
            "Online Train Reservation System | Admin"
        );
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(Color.GRAY);

        mainPanel.add(footerLabel, BorderLayout.SOUTH);

        add(mainPanel);

        // Button Actions
        addButton.addActionListener(e -> addTrain());
        updateButton.addActionListener(e -> updateTrain());
        deleteButton.addActionListener(e -> deleteTrain());
        clearButton.addActionListener(e -> clearForm());
        refreshButton.addActionListener(e -> loadTrains());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillForm();
            }
        });

        loadTrains();
    }

    private JTextField createTextField() {

        JTextField field = new JTextField();
        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(150, 34));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(190, 200, 205)),
            new EmptyBorder(5, 8, 5, 8)
        ));

        return field;
    }

    private void addFormField(
        JPanel panel, String labelText, JTextField field) {

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(NAVY);

        panel.add(label);
        panel.add(field);
    }

    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(TEAL);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 15, 10, 15));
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

    private void loadTrains() {

        model.setRowCount(0);

        try {

            List<Train> trains = dao.getAllTrains();

            if (trains == null) {
                trains = new ArrayList<>();
            }

            for (Train t : trains) {

                model.addRow(new Object[]{
                    t.getTrainId(),
                    t.getTrainNumber(),
                    t.getTrainName(),
                    t.getSource(),
                    t.getDestination(),
                    t.getDepartureTime(),
                    t.getArrivalTime(),
                    t.getTotalSeats(),
                    t.getAvailableSeats(),
                    t.getFarePerSeat()
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Error loading trains: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void addTrain() {

        try {

            Train train = getFormTrain();

            if (dao.addTrain(train)) {

                JOptionPane.showMessageDialog(
                    this, "Train Added Successfully!"
                );

                loadTrains();
                clearForm();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Unable to add train. Check train number and database."
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter valid train details.\n" + e.getMessage(),
                "Invalid Details",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void updateTrain() {

        if (selectedTrainId == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select a train first."
            );
            return;
        }

        try {

            Train train = getFormTrain();
            train.setTrainId(selectedTrainId);

            if (dao.updateTrain(train)) {

                JOptionPane.showMessageDialog(
                    this, "Train Updated Successfully!"
                );

                loadTrains();
                clearForm();

            } else {

                JOptionPane.showMessageDialog(
                    this, "Train update failed."
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter valid train details.\n" + e.getMessage(),
                "Invalid Details",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void deleteTrain() {

        if (selectedTrainId == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select a train first."
            );
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this train?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {

            if (dao.deleteTrain(selectedTrainId)) {

                JOptionPane.showMessageDialog(
                    this, "Train Deleted Successfully!"
                );

                loadTrains();
                clearForm();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Delete failed. This train may have existing bookings."
                );
            }
        }
    }

    private Train getFormTrain() {

        String number = numberField.getText().trim();
        String name = nameField.getText().trim();
        String source = sourceField.getText().trim();
        String destination = destinationField.getText().trim();
        String departure = departureField.getText().trim();
        String arrival = arrivalField.getText().trim();

        if (number.isEmpty() || name.isEmpty() || source.isEmpty()
                || destination.isEmpty() || departure.isEmpty()
                || arrival.isEmpty() || totalSeatsField.getText().trim().isEmpty()
                || availableSeatsField.getText().trim().isEmpty()
                || fareField.getText().trim().isEmpty()) {

            throw new IllegalArgumentException("All fields are required.");
        }

        int total = Integer.parseInt(totalSeatsField.getText().trim());
        int available = Integer.parseInt(availableSeatsField.getText().trim());
        double fare = Double.parseDouble(fareField.getText().trim());

        if (total <= 0 || available < 0 || available > total) {
            throw new IllegalArgumentException("Invalid seat values.");
        }

        if (!Double.isFinite(fare) || fare <= 0) {
            throw new IllegalArgumentException("Invalid fare amount.");
        }

        return new Train(
            number, name, source, destination,
            departure, arrival, total, available, fare
        );
    }

    private void fillForm() {

        int row = table.getSelectedRow();

        if (row == -1) {
            return;
        }

        selectedTrainId = Integer.parseInt(
            model.getValueAt(row, 0).toString()
        );

        numberField.setText(model.getValueAt(row, 1).toString());
        nameField.setText(model.getValueAt(row, 2).toString());
        sourceField.setText(model.getValueAt(row, 3).toString());
        destinationField.setText(model.getValueAt(row, 4).toString());
        departureField.setText(model.getValueAt(row, 5).toString());
        arrivalField.setText(model.getValueAt(row, 6).toString());
        totalSeatsField.setText(model.getValueAt(row, 7).toString());
        availableSeatsField.setText(model.getValueAt(row, 8).toString());
        fareField.setText(model.getValueAt(row, 9).toString());
    }

    private void clearForm() {

        numberField.setText("");
        nameField.setText("");
        sourceField.setText("");
        destinationField.setText("");
        departureField.setText("");
        arrivalField.setText("");
        totalSeatsField.setText("");
        availableSeatsField.setText("");
        fareField.setText("");

        selectedTrainId = -1;
        table.clearSelection();
    }
}