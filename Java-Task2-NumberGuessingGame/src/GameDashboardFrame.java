import javax.swing.*;
import java.awt.*;

public class GameDashboardFrame extends JFrame {

    private final String username;

    private final Color NAVY = new Color(18, 32, 55);
    private final Color TEAL = new Color(0, 170, 155);
    private final Color LIGHT = new Color(245, 248, 252);
    private final Color TEXT = new Color(55, 65, 81);

    public GameDashboardFrame(String username) {

        this.username = username;

        setTitle("GUESS MASTER | Dashboard");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(800, 550));

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(LIGHT);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(
            BorderFactory.createEmptyBorder(22, 35, 22, 35)
        );

        JLabel logo = new JLabel("GUESS MASTER");
        logo.setFont(new Font("Arial", Font.BOLD, 25));
        logo.setForeground(Color.WHITE);

        JButton logoutButton = new JButton("LOGOUT");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 12));
        logoutButton.setBackground(TEAL);
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setBorderPainted(false);
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        header.add(logo, BorderLayout.WEST);
        header.add(logoutButton, BorderLayout.EAST);

        // CENTER CONTENT
        JPanel content = new JPanel();
        content.setBackground(LIGHT);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(
            BorderFactory.createEmptyBorder(35, 45, 35, 45)
        );

        JLabel welcome = new JLabel("Welcome, " + username + "!");
        welcome.setFont(new Font("Arial", Font.BOLD, 30));
        welcome.setForeground(NAVY);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "Your gaming journey starts here."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        content.add(welcome);
        content.add(Box.createVerticalStrut(8));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(35));

        // FEATURE CARDS
        JPanel cards = new JPanel(new GridLayout(2, 2, 20, 20));
        cards.setBackground(LIGHT);
        cards.setMaximumSize(new Dimension(750, 330));

        JButton playButton = createCard(
            "PLAY GAME",
            "Challenge yourself with a new number."
        );

        JButton historyButton = createCard(
            "SCORE HISTORY",
            "View your previous game results."
        );

        JButton leaderboardButton = createCard(
            "LEADERBOARD",
            "See the top players and scores."
        );

        JButton profileButton = createCard(
            "MY PROFILE",
            "Check your gaming performance."
        );

        cards.add(playButton);
        cards.add(historyButton);
        cards.add(leaderboardButton);
        cards.add(profileButton);

        // KEEP EXISTING FEATURES CONNECTED
        playButton.addActionListener(e -> openGame());

        historyButton.addActionListener(e ->
            new ScoreHistoryFrame(username)
        );

        leaderboardButton.addActionListener(e ->
            new LeaderboardFrame()
        );

        profileButton.addActionListener(e ->
            new ProfileFrame(username)
        );

        content.add(cards);
        content.add(Box.createVerticalGlue());

        JLabel footer = new JLabel(
            "GUESS MASTER  |  Think Smart. Guess Right."
        );
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setForeground(Color.GRAY);
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);

        content.add(footer);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(content, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    private JButton createCard(String title, String description) {

        JButton button = new JButton(
            "<html><center><b>" + title + "</b><br><br>"
            + "<font size='3'>" + description
            + "</font></center></html>"
        );

        button.setBackground(Color.WHITE);
        button.setForeground(NAVY);
        button.setFont(new Font("Arial", Font.BOLD, 17));
        button.setFocusPainted(false);
        button.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 228, 238), 1
                ),
                BorderFactory.createEmptyBorder(20, 15, 20, 15)
            )
        );
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private void openGame() {

        NumberGuessingGameGUI game =
            new NumberGuessingGameGUI(username);

        game.setVisible(true);
    }
}