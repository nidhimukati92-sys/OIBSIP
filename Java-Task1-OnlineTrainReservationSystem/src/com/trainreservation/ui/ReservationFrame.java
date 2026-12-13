package com.trainreservation.ui;

import com.trainreservation.dao.PassengerDAO;
import com.trainreservation.dao.ReservationDAO;
import com.trainreservation.dao.TrainDAO;
import com.trainreservation.model.Train;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservationFrame extends JFrame {

    private int userId;

    private JTextField userIdField;
    private JTextField trainIdField, trainNameField;
    private JTextField trainNumberField, sourceField, destinationField;
    private JTextField passengerNameField, ageField;
    private JTextField seatsField, fareField, totalFareField, dateField;

    private JComboBox<String> trainBox;
    private JComboBox<String> genderBox;

    private List<Train> trainList;

    private final Color NAVY = new Color(20, 40, 63);
    private final Color TEAL = new Color(8, 127, 131);
    private final Color IVORY = new Color(248, 247, 242);
    private final Color GOLD = new Color(214, 168, 92);

    public ReservationFrame(int userId) {

        this.userId = userId;

        setTitle("Train Ticket Reservation");
        setSize(850, 800);
        setMinimumSize(new Dimension(650, 650));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(IVORY);
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 30, 20, 30)
        );

        // HEADER
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(NAVY);
        header.setBorder(
            BorderFactory.createEmptyBorder(20, 15, 20, 15)
        );

        JLabel title = new JLabel("TRAIN TICKET RESERVATION");
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "Enter passenger and journey details to book your ticket"
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(220, 225, 230));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(title);
        header.add(Box.createVerticalStrut(8));
        header.add(subtitle);

        // FORM PANEL
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(IVORY);
        formPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 35, 20, 35)
        );

        userIdField = new JTextField(String.valueOf(userId));
        userIdField.setEditable(false);

        trainBox = new JComboBox<>();

        trainIdField = new JTextField();
        trainNameField = new JTextField();
        trainNumberField = new JTextField();
        sourceField = new JTextField();
        destinationField = new JTextField();

        passengerNameField = new JTextField();
        ageField = new JTextField();
        seatsField = new JTextField();

        fareField = new JTextField();
        totalFareField = new JTextField();
        dateField = new JTextField();

        genderBox = new JComboBox<>(
            new String[]{"Male", "Female", "Other"}
        );

        // READ ONLY FIELDS
        trainIdField.setEditable(false);
        trainNameField.setEditable(false);
        trainNumberField.setEditable(false);
        sourceField.setEditable(false);
        destinationField.setEditable(false);
        fareField.setEditable(false);
        totalFareField.setEditable(false);

        JTextField[] fields = {
            userIdField, trainIdField, trainNameField,
            trainNumberField, sourceField, destinationField,
            passengerNameField, ageField, seatsField,
            fareField, totalFareField, dateField
        };

        for (JTextField field : fields) {
            styleTextField(field);
        }

        styleComboBox(trainBox);
        styleComboBox(genderBox);

        trainBox.setToolTipText("Select your train");

        dateField.setToolTipText("Format: YYYY-MM-DD");

        // FORM ROWS
        int row = 0;

        addFormRow(formPanel, row++, "User ID:", userIdField);
        addFormRow(formPanel, row++, "Select Train:", trainBox);
        addFormRow(formPanel, row++, "Train ID:", trainIdField);
        addFormRow(formPanel, row++, "Train Name:", trainNameField);
        addFormRow(formPanel, row++, "Train Number:", trainNumberField);
        addFormRow(formPanel, row++, "Source:", sourceField);
        addFormRow(formPanel, row++, "Destination:", destinationField);

        addFormRow(formPanel, row++, "Passenger Name:", passengerNameField);
        addFormRow(formPanel, row++, "Gender:", genderBox);
        addFormRow(formPanel, row++, "Age:", ageField);
        addFormRow(formPanel, row++, "Number of Seats:", seatsField);
        addFormRow(formPanel, row++, "Fare Per Seat:", fareField);
        addFormRow(formPanel, row++, "Total Fare:", totalFareField);
        addFormRow(
            formPanel, row++, "Journey Date (YYYY-MM-DD):", dateField
        );

        // BOOK BUTTON
        JButton bookButton = new JButton("BOOK TICKET");
        styleButton(bookButton);

        GridBagConstraints buttonConstraints = new GridBagConstraints();
        buttonConstraints.gridx = 0;
        buttonConstraints.gridy = row;
        buttonConstraints.gridwidth = 2;
        buttonConstraints.insets = new Insets(25, 5, 10, 5);
        buttonConstraints.fill = GridBagConstraints.HORIZONTAL;

        formPanel.add(bookButton, buttonConstraints);

        // SCROLL PANEL
        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getViewport().setBackground(IVORY);

        // FOOTER
        JLabel footer = new JLabel(
            "YOUR JOURNEY, OUR PRIORITY",
            SwingConstants.CENTER
        );
        footer.setFont(new Font("SansSerif", Font.BOLD, 11));
        footer.setForeground(TEAL);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        // LOAD TRAINS
        loadTrains();

        trainBox.addActionListener(e -> updateSelectedTrain());

        // AUTOMATIC FARE CALCULATION
        seatsField.getDocument().addDocumentListener(
            new DocumentListener() {

                public void insertUpdate(DocumentEvent e) {
                    updateTotalFare();
                }

                public void removeUpdate(DocumentEvent e) {
                    updateTotalFare();
                }

                public void changedUpdate(DocumentEvent e) {
                    updateTotalFare();
                }
            }
        );

        bookButton.addActionListener(e -> bookTicket());

        getRootPane().setDefaultButton(bookButton);

        if (trainList.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "No trains found! Please add a train first."
            );
        }
    }

    // FIELD STYLING
    private void styleTextField(JTextField field) {

        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(350, 36));

        Color borderColor = field.isEditable()
            ? TEAL : new Color(190, 195, 200);

        field.setBackground(
            field.isEditable() ? Color.WHITE : new Color(235, 238, 240)
        );

        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            )
        );
    }

    // COMBO BOX STYLING
    private void styleComboBox(JComboBox<String> box) {

        box.setFont(new Font("SansSerif", Font.PLAIN, 14));
        box.setBackground(Color.WHITE);
        box.setPreferredSize(new Dimension(350, 36));
    }

    // FORM ROW DESIGN
    private void addFormRow(
        JPanel panel, int row, String labelText, JComponent component
    ) {

        GridBagConstraints labelConstraints = new GridBagConstraints();

        labelConstraints.gridx = 0;
        labelConstraints.gridy = row;
        labelConstraints.anchor = GridBagConstraints.WEST;
        labelConstraints.insets = new Insets(7, 5, 7, 20);

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setForeground(NAVY);

        panel.add(label, labelConstraints);

        GridBagConstraints fieldConstraints = new GridBagConstraints();

        fieldConstraints.gridx = 1;
        fieldConstraints.gridy = row;
        fieldConstraints.weightx = 1;
        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        fieldConstraints.insets = new Insets(7, 5, 7, 5);

        panel.add(component, fieldConstraints);
    }

    // BUTTON DESIGN
    private void styleButton(JButton button) {

        button.setBackground(TEAL);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 15));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setBorder(
            BorderFactory.createEmptyBorder(13, 20, 13, 20)
        );
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(new Color(5, 100, 105));
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(TEAL);
            }
        });
    }

    // LOAD TRAINS FROM DATABASE
    private void loadTrains() {

        TrainDAO trainDAO = new TrainDAO();
        trainList = trainDAO.getAllTrains();

        if (trainList == null) {
            trainList = new ArrayList<>();
        }

        trainBox.removeAllItems();

        for (Train train : trainList) {

            String display = train.getTrainId()
                + " - " + train.getTrainName()
                + " (" + train.getTrainNumber() + ")";

            trainBox.addItem(display);
        }

        if (!trainList.isEmpty()) {
            trainBox.setSelectedIndex(0);
            updateSelectedTrain();
        }
    }

    private Train getSelectedTrain() {

        if (trainList == null) {
            return null;
        }

        int index = trainBox.getSelectedIndex();

        if (index < 0 || index >= trainList.size()) {
            return null;
        }

        return trainList.get(index);
    }

    // AUTO POPULATE TRAIN DETAILS
    private void updateSelectedTrain() {

        Train train = getSelectedTrain();

        if (train == null) {
            return;
        }

        trainIdField.setText(String.valueOf(train.getTrainId()));
        trainNameField.setText(train.getTrainName());
        trainNumberField.setText(train.getTrainNumber());
        sourceField.setText(train.getSource());
        destinationField.setText(train.getDestination());

        fareField.setText(String.valueOf(train.getFarePerSeat()));

        updateTotalFare();
    }

    // AUTOMATIC TOTAL FARE CALCULATION
    private void updateTotalFare() {

        Train train = getSelectedTrain();

        if (train == null) {
            totalFareField.setText("");
            return;
        }

        try {

            int seats = Integer.parseInt(seatsField.getText().trim());

            if (seats > 0) {
                double total = train.getFarePerSeat() * seats;
                totalFareField.setText(String.valueOf(total));
            } else {
                totalFareField.setText("");
            }

        } catch (NumberFormatException ex) {
            totalFareField.setText("");
        }
    }

    // BOOK TICKET
    private void bookTicket() {

        String name = passengerNameField.getText().trim();
        String ageText = ageField.getText().trim();
        String seatsText = seatsField.getText().trim();
        String dateText = dateField.getText().trim();

        if (name.isEmpty() || ageText.isEmpty()
            || seatsText.isEmpty() || dateText.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill all fields!"
            );
            return;
        }

        if (!name.matches("[\\p{L} .'-]+")) {
            JOptionPane.showMessageDialog(
                this, "Enter a valid passenger name!"
            );
            return;
        }

        try {

            int age = Integer.parseInt(ageText);
            int seats = Integer.parseInt(seatsText);

            Train selectedTrain = getSelectedTrain();

            if (selectedTrain == null) {
                JOptionPane.showMessageDialog(
                    this, "Please select a train!"
                );
                return;
            }

            int trainId = selectedTrain.getTrainId();
            double fare = selectedTrain.getFarePerSeat() * seats;

            if (this.userId <= 0) {
                JOptionPane.showMessageDialog(
                    this, "User ID must be positive!"
                );
                return;
            }

            if (age < 1 || age > 120) {
                JOptionPane.showMessageDialog(
                    this, "Age must be between 1 and 120!"
                );
                return;
            }

            if (seats <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Number of seats must be greater than zero!"
                );
                return;
            }

            if (seats > selectedTrain.getAvailableSeats()) {
                JOptionPane.showMessageDialog(
                    this, "Not enough available seats!"
                );
                return;
            }

            if (!Double.isFinite(fare) || fare <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Invalid fare!"
                );
                return;
            }

            LocalDate selectedDate = LocalDate.parse(dateText);

            if (selectedDate.isBefore(LocalDate.now())) {
                JOptionPane.showMessageDialog(
                    this, "Journey date cannot be in the past!"
                );
                return;
            }

            Date journeyDate = Date.valueOf(selectedDate);

            ReservationDAO dao = new ReservationDAO();

            int bookingId = dao.bookTicket(
                this.userId, trainId, seats, fare, journeyDate
            );

            if (bookingId > 0) {

                PassengerDAO passengerDAO = new PassengerDAO();

                boolean passengerSaved = passengerDAO.addPassenger(
                    bookingId,
                    name,
                    genderBox.getSelectedItem().toString(),
                    age
                );

                if (passengerSaved) {

                    String pnr = dao.getPNRByBookingId(bookingId);

                    JOptionPane.showMessageDialog(
                        this,
                        "Booking Successful!\n"
                        + "Booking ID: " + bookingId
                        + "\nPNR: " + pnr
                        + "\nTrain: " + selectedTrain.getTrainName()
                        + "\nTotal Fare: " + fare
                    );

                    loadTrains();

                } else {

                    JOptionPane.showMessageDialog(
                        this,
                        "Booking created, but passenger details "
                        + "could not be saved. Contact support."
                    );
                }

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Booking Failed! Check User ID and available seats."
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Enter valid numeric values!"
            );

        } catch (java.time.format.DateTimeParseException ex) {

            JOptionPane.showMessageDialog(
                this, "Enter date in YYYY-MM-DD format!"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this, "Error: " + ex.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new ReservationFrame(-1).setVisible(true)
        );
    }
}