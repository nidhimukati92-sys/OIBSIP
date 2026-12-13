import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class LoginFrame extends JFrame {

    private final AuthService authService = new AuthService();

    private JTextField usernameField;
    private JPasswordField passwordField;

    private final Color NAVY = new Color(18, 32, 55);
    private final Color TEAL = new Color(0, 170, 155);
    private final Color LIGHT = new Color(245, 248, 252);

    public LoginFrame() {

        setTitle("GUESS MASTER | Player Login");
        setSize(850, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        // LEFT BRANDING PANEL
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(NAVY);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(
            BorderFactory.createEmptyBorder(40, 30, 40, 30)
        );

        JLabel icon = new JLabel("GM");
        icon.setFont(new Font("Arial", Font.BOLD, 48));
        icon.setForeground(TEAL);
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel logo = new JLabel("GUESS MASTER");
        logo.setFont(new Font("Arial", Font.BOLD, 29));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel tagline = new JLabel("Think Smart. Guess Right.");
        tagline.setFont(new Font("Arial", Font.PLAIN, 16));
        tagline.setForeground(TEAL);
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel(
            "<html><center>Challenge your mind.<br>"
            + "Improve your skills.<br>"
            + "Compete with other players.</center></html>"
        );

        description.setFont(new Font("Arial", Font.PLAIN, 15));
        description.setForeground(new Color(210, 220, 235));
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(icon);
        leftPanel.add(Box.createVerticalStrut(18));
        leftPanel.add(logo);
        leftPanel.add(Box.createVerticalStrut(12));
        leftPanel.add(tagline);
        leftPanel.add(Box.createVerticalStrut(35));
        leftPanel.add(description);
        leftPanel.add(Box.createVerticalGlue());

        // RIGHT LOGIN PANEL
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(LIGHT);
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBorder(
            BorderFactory.createEmptyBorder(65, 45, 45, 45)
        );

        JLabel heading = new JLabel("Welcome Back!");
        heading.setFont(new Font("Arial", Font.BOLD, 29));
        heading.setForeground(NAVY);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "Sign in to access your gaming dashboard"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel userLabel = new JLabel("USERNAME");
        styleLabel(userLabel);

        usernameField = new JTextField();
        styleField(usernameField);

        JLabel passLabel = new JLabel("PASSWORD");
        styleLabel(passLabel);

        passwordField = new JPasswordField();
        styleField(passwordField);

        JButton loginButton = new JButton("LOGIN TO YOUR ACCOUNT");
        styleButton(loginButton, TEAL);

        JButton registerButton = new JButton("CREATE NEW ACCOUNT");
        styleButton(registerButton, NAVY);

        JLabel footer = new JLabel("GUESS MASTER | Player Portal");
        footer.setFont(new Font("Arial", Font.PLAIN, 11));
        footer.setForeground(Color.GRAY);
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginButton.addActionListener(e -> login());
        registerButton.addActionListener(e ->
            new RegisterFrame()
        );

        rightPanel.add(heading);
        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(subtitle);
        rightPanel.add(Box.createVerticalStrut(35));

        rightPanel.add(userLabel);
        rightPanel.add(Box.createVerticalStrut(6));
        rightPanel.add(usernameField);
        rightPanel.add(Box.createVerticalStrut(20));

        rightPanel.add(passLabel);
        rightPanel.add(Box.createVerticalStrut(6));
        rightPanel.add(passwordField);
        rightPanel.add(Box.createVerticalStrut(30));

        rightPanel.add(loginButton);
        rightPanel.add(Box.createVerticalStrut(14));
        rightPanel.add(registerButton);
        rightPanel.add(Box.createVerticalGlue());
        rightPanel.add(footer);

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);
    }

    private void styleLabel(JLabel label) {
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(NAVY);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    private void styleField(JTextField field) {
        field.setMaximumSize(new Dimension(290, 42));
        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setBackground(Color.WHITE);
        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(210, 218, 230)
                ),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            )
        );
        field.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    private void styleButton(JButton button, Color color) {
        button.setMaximumSize(new Dimension(290, 45));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void login() {

        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();

        if (username.isEmpty() || password.length == 0) {
            JOptionPane.showMessageDialog(
                this, "Please enter username and password."
            );
            Arrays.fill(password, '\0');
            return;
        }

        boolean success = authService.login(username, password);
        Arrays.fill(password, '\0');
        passwordField.setText("");

        if (success) {
            JOptionPane.showMessageDialog(this, "Login successful!");
            openDashboard(username);
        } else {
            JOptionPane.showMessageDialog(
                this, "Invalid username or password."
            );
        }
    }

    private void register() {

        JTextField newUsername = new JTextField(15);
        JPasswordField newPassword = new JPasswordField(15);

        JPanel panel = new JPanel(new GridLayout(2, 2, 8, 12));
        panel.add(new JLabel("Username:"));
        panel.add(newUsername);
        panel.add(new JLabel("Password:"));
        panel.add(newPassword);

        int result = JOptionPane.showConfirmDialog(
            this, panel, "Create Account",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        char[] password = newPassword.getPassword();

        String message = authService.register(
            newUsername.getText(), password
        );

        Arrays.fill(password, '\0');
        newPassword.setText("");

        if ("SUCCESS".equals(message)) {
            JOptionPane.showMessageDialog(
                this, "Account created successfully! Please login."
            );
        } else {
            JOptionPane.showMessageDialog(this, message);
        }
    }

    private void openDashboard(String username) {

        dispose();

        GameDashboardFrame dashboard =
            new GameDashboardFrame(username);

        dashboard.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new LoginFrame().setVisible(true)
        );
    }
}