package com.trainreservation.ui;

import com.trainreservation.dao.UserDAO;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private final Color NAVY = new Color(20, 40, 63);
    private final Color TEAL = new Color(8, 127, 131);
    private final Color IVORY = new Color(248, 247, 242);
    private final Color GOLD = new Color(214, 168, 92);

    public LoginFrame() {

        setTitle("Online Train Reservation System");
        setSize(900, 560);
        setMinimumSize(new Dimension(750, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));
        mainPanel.setBackground(IVORY);

        // LEFT BRANDING PANEL
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(NAVY);
        leftPanel.setBorder(
            BorderFactory.createEmptyBorder(40, 35, 40, 35)
        );

        JLabel logo = new JLabel("RAILWAY");
        logo.setFont(new Font("SansSerif", Font.BOLD, 17));
        logo.setForeground(GOLD);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel welcome = new JLabel(
            "<html><center>Welcome to<br>Train Reservation</center></html>"
        );
        welcome.setFont(new Font("SansSerif", Font.BOLD, 27));
        welcome.setForeground(Color.WHITE);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel(
            "<html><center>Book your journey easily and<br>"
            + "travel with comfort and convenience.</center></html>"
        );
        description.setFont(new Font("SansSerif", Font.PLAIN, 14));
        description.setForeground(new Color(220, 225, 230));
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel tagline = new JLabel("YOUR JOURNEY, OUR PRIORITY");
        tagline.setFont(new Font("SansSerif", Font.BOLD, 11));
        tagline.setForeground(GOLD);
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(logo);
        leftPanel.add(Box.createVerticalStrut(35));
        leftPanel.add(welcome);
        leftPanel.add(Box.createVerticalStrut(22));
        leftPanel.add(description);
        leftPanel.add(Box.createVerticalStrut(35));
        leftPanel.add(tagline);
        leftPanel.add(Box.createVerticalGlue());

        // RIGHT LOGIN PANEL
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(IVORY);
        rightPanel.setBorder(
            BorderFactory.createEmptyBorder(55, 55, 55, 55)
        );

        JLabel title = new JLabel("Welcome Back!");
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(NAVY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Login to continue your journey");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel usernameLabel = new JLabel("Username");
        JLabel passwordLabel = new JLabel("Password");

        usernameLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        passwordLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        usernameLabel.setForeground(NAVY);
        passwordLabel.setForeground(NAVY);

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        styleTextField(usernameField);
        styleTextField(passwordField);

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");

        styleButton(loginButton, TEAL);
        styleButton(registerButton, NAVY);

        loginButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                loginButton.setBackground(new Color(5, 100, 105));
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                loginButton.setBackground(TEAL);
            }
        });

        registerButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                registerButton.setBackground(new Color(35, 60, 85));
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                registerButton.setBackground(NAVY);
            }
        });

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 12, 0));
        buttonPanel.setBackground(IVORY);
        buttonPanel.setMaximumSize(new Dimension(350, 45));
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);

        rightPanel.add(Box.createVerticalGlue());
        rightPanel.add(title);
        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(subtitle);
        rightPanel.add(Box.createVerticalStrut(45));

        rightPanel.add(usernameLabel);
        rightPanel.add(Box.createVerticalStrut(8));
        rightPanel.add(usernameField);
        rightPanel.add(Box.createVerticalStrut(22));

        rightPanel.add(passwordLabel);
        rightPanel.add(Box.createVerticalStrut(8));
        rightPanel.add(passwordField);
        rightPanel.add(Box.createVerticalStrut(35));

        rightPanel.add(buttonPanel);
        rightPanel.add(Box.createVerticalGlue());

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        setContentPane(mainPanel);

        loginButton.addActionListener(e -> loginUser());
        registerButton.addActionListener(e -> registerUser());

        getRootPane().setDefaultButton(loginButton);
    }

    private void styleTextField(JTextField field) {

        field.setFont(new Font("SansSerif", Font.PLAIN, 15));
        field.setPreferredSize(new Dimension(350, 40));
        field.setMaximumSize(new Dimension(350, 40));

        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(TEAL),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            )
        );
    }

    private void styleButton(JButton button, Color color) {

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setBorder(
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        );
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void loginUser() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please enter username and password!"
            );
            return;
        }

        UserDAO dao = new UserDAO();
        String role = dao.getRole(username, password);
        int userId = dao.getUserId(username, password);

        if (role != null) {

            JOptionPane.showMessageDialog(this, "Login Successful!");

            if ("admin".equalsIgnoreCase(role)) {
                new AdminDashboardFrame().setVisible(true);
            } else {
                new MainMenuFrame(userId).setVisible(true);
            }

            dispose();

        } else {
            JOptionPane.showMessageDialog(
                this, "Invalid Username or Password!"
            );
        }
    }

    private void registerUser() {

        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField newUsernameField = new JTextField();
        JPasswordField newPasswordField = new JPasswordField();

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));

        form.add(new JLabel("Full Name:"));
        form.add(nameField);

        form.add(new JLabel("Email:"));
        form.add(emailField);

        form.add(new JLabel("Phone:"));
        form.add(phoneField);

        form.add(new JLabel("Username:"));
        form.add(newUsernameField);

        form.add(new JLabel("Password:"));
        form.add(newPasswordField);

        int result = JOptionPane.showConfirmDialog(
            this,
            form,
            "New User Registration",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String username = newUsernameField.getText().trim();
        String password = new String(newPasswordField.getPassword());

        if (name.isEmpty() || email.isEmpty() ||
            phone.isEmpty() || username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill all fields!"
            );
            return;
        }

        if (password.length() < 6) {
            JOptionPane.showMessageDialog(
                this, "Password must contain at least 6 characters!"
            );
            return;
        }

        UserDAO dao = new UserDAO();

        if (dao.registerUser(username, password, name, email, phone)) {

            JOptionPane.showMessageDialog(
                this, "Registration Successful! Please Login."
            );

            usernameField.setText(username);
            passwordField.setText("");

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Registration failed! Username may already exist. Please check the terminal."
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}