import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class RegisterFrame extends JFrame {

    private final AuthService authService = new AuthService();

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    private final Color NAVY = new Color(18, 32, 55);
    private final Color TEAL = new Color(0, 170, 155);
    private final Color LIGHT = new Color(245, 248, 252);

    public RegisterFrame() {

        setTitle("GUESS MASTER - Create Account");
        setSize(600, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(LIGHT);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(35, 90, 35, 90)
        );

        JLabel heading = new JLabel("Create Your Account");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(NAVY);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "Join GUESS MASTER and start playing!"
        );
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        usernameField = new JTextField();
        passwordField = new JPasswordField();
        confirmPasswordField = new JPasswordField();


        JButton registerButton = new JButton("CREATE ACCOUNT");
        styleButton(registerButton);

        JLabel note = new JLabel(
            "Username: 3-20 characters | Password: minimum 8 characters"
        );
        note.setFont(new Font("Arial", Font.PLAIN, 10));
        note.setForeground(Color.GRAY);
        note.setAlignmentX(Component.CENTER_ALIGNMENT);

        registerButton.addActionListener(e -> register());

        mainPanel.add(heading);
        mainPanel.add(Box.createVerticalStrut(8));
        mainPanel.add(subtitle);
        mainPanel.add(Box.createVerticalStrut(25));
        

        addField(mainPanel, "USERNAME", usernameField);
        addField(mainPanel, "PASSWORD", passwordField);
        addField(mainPanel, "CONFIRM PASSWORD", confirmPasswordField);

        mainPanel.add(registerButton);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(note);

        add(mainPanel);
        setVisible(true);
    }

    private void addField(
            JPanel panel, String labelText, JTextField field) {

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(NAVY);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        field.setMaximumSize(new Dimension(400, 40));
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(210, 218, 230)
                ),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            )
        );
        field.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(field);
        panel.add(Box.createVerticalStrut(15));
    }

    private void styleButton(JButton button) {

        button.setMaximumSize(new Dimension(400, 45));
        button.setBackground(TEAL);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void register() {

        String username = usernameField.getText().trim();

        char[] password = passwordField.getPassword();
        char[] confirmPassword = confirmPasswordField.getPassword();

        if (!Arrays.equals(password, confirmPassword)) {

            JOptionPane.showMessageDialog(
                this, "Passwords do not match."
            );

            Arrays.fill(password, '\0');
            Arrays.fill(confirmPassword, '\0');
            return;
        }

        String message = authService.register(username, password);

        Arrays.fill(password, '\0');
        Arrays.fill(confirmPassword, '\0');

        passwordField.setText("");
        confirmPasswordField.setText("");

        if ("SUCCESS".equals(message)) {

            JOptionPane.showMessageDialog(
                this,
                "Account created successfully! Please login."
            );

            dispose();

        } else {

            JOptionPane.showMessageDialog(this, message);
        }
    }
}