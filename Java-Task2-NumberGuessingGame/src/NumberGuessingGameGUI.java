import javax.swing.*;
import java.awt.*;
import java.util.Random;
import java.sql.*;

public class NumberGuessingGameGUI extends JFrame {

    private final Random random = new Random();
    private final ScoreService scoreService = new ScoreService();

    private String username;

    private int number;
    private int attempts;
    private int maxAttempts;

    private int score = 0;
    private int highScore = 0;
    private int roundScore = 0;

    private boolean roundSaved = false;

    private JTextField guessField;
    private JLabel messageLabel;
    private JLabel attemptsLabel;
    private JLabel scoreLabel;
    private JLabel highScoreLabel;
    private JComboBox<String> difficultyBox;
    private JButton guessButton;
    private JButton restartButton;

    private final Color NAVY = new Color(18, 32, 55);
    private final Color TEAL = new Color(0, 150, 136);
    private final Color LIGHT = new Color(245, 248, 252);
    private final Color WHITE = Color.WHITE;

    public NumberGuessingGameGUI(String username) {

        this.username = username;

        setTitle("GUESS MASTER | Number Guessing Game");
        setSize(650, 620);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(LIGHT);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(
            BorderFactory.createEmptyBorder(20, 30, 20, 30)
        );

        JLabel title = new JLabel("GUESS MASTER");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(WHITE);

        JLabel playerLabel = new JLabel("PLAYER: " + username);
        playerLabel.setFont(new Font("Arial", Font.BOLD, 13));
        playerLabel.setForeground(new Color(170, 220, 215));

        header.add(title, BorderLayout.WEST);
        header.add(playerLabel, BorderLayout.EAST);

        // GAME PANEL
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(LIGHT);

        JLabel subtitle = new JLabel(
            "Guess a number between 1 and 100"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(new Color(90, 105, 125));
        subtitle.setBounds(65, 20, 520, 30);
        panel.add(subtitle);

        JLabel difficultyLabel = new JLabel("SELECT DIFFICULTY");
        difficultyLabel.setFont(new Font("Arial", Font.BOLD, 13));
        difficultyLabel.setForeground(NAVY);
        difficultyLabel.setBounds(65, 75, 150, 30);
        panel.add(difficultyLabel);

        difficultyBox = new JComboBox<>(
            new String[]{"Easy", "Medium", "Hard"}
        );
        difficultyBox.setBounds(220, 75, 200, 35);
        difficultyBox.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(difficultyBox);

        JLabel instruction = new JLabel("ENTER YOUR GUESS");
        instruction.setFont(new Font("Arial", Font.BOLD, 13));
        instruction.setForeground(NAVY);
        instruction.setBounds(65, 135, 350, 25);
        panel.add(instruction);

        guessField = new JTextField();
        guessField.setBounds(65, 165, 350, 50);
        guessField.setFont(new Font("Arial", Font.BOLD, 22));
        guessField.setHorizontalAlignment(JTextField.CENTER);
        guessField.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(200, 215, 230), 2
                ),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            )
        );
        panel.add(guessField);

        guessButton = new JButton("SUBMIT GUESS");
        guessButton.setBounds(65, 235, 350, 45);
        styleButton(guessButton, TEAL);
        panel.add(guessButton);

        messageLabel = new JLabel(
            "Welcome! Enter your first guess."
        );
        messageLabel.setFont(new Font("Arial", Font.BOLD, 15));
        messageLabel.setForeground(NAVY);
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        messageLabel.setBounds(45, 305, 520, 35);
        panel.add(messageLabel);

        // STATISTICS
        JPanel statsPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        statsPanel.setBounds(65, 365, 485, 85);
        statsPanel.setBackground(LIGHT);

        scoreLabel = createStatLabel("TOTAL SCORE", "0");
        highScoreLabel = createStatLabel("BEST ROUND", "0");

        statsPanel.add(scoreLabel);
        statsPanel.add(highScoreLabel);
        panel.add(statsPanel);

        attemptsLabel = new JLabel("Attempts remaining: 0");
        attemptsLabel.setBounds(65, 465, 485, 25);
        attemptsLabel.setHorizontalAlignment(SwingConstants.CENTER);
        attemptsLabel.setFont(new Font("Arial", Font.BOLD, 14));
        attemptsLabel.setForeground(NAVY);
        panel.add(attemptsLabel);

        // PLAY AGAIN
        restartButton = new JButton("PLAY AGAIN");
        restartButton.setBounds(65, 510, 350, 42);
        styleButton(restartButton, NAVY);
        panel.add(restartButton);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(panel, BorderLayout.CENTER);

        add(mainPanel);

        guessButton.addActionListener(e -> checkGuess());
        guessField.addActionListener(e -> checkGuess());
        restartButton.addActionListener(e -> startNewGame());
        difficultyBox.addActionListener(e -> startNewGame());

        // LOAD PREVIOUS SCORES FROM DATABASE
        loadPlayerStats();

        startNewGame();

        setVisible(true);
    }

    private void loadPlayerStats() {

        String sql =
            "SELECT COALESCE(SUM(score), 0) AS total_score, "
            + "COALESCE(MAX(score), 0) AS best_score "
            + "FROM game_history WHERE username = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Unable to load previous scores."
                );
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, username);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        score = rs.getInt("total_score");
                        highScore = rs.getInt("best_score");

                        updateScoreLabels();
                    }
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load scores: " + e.getMessage()
            );
        }
    }

    private void updateScoreLabels() {

        scoreLabel.setText(
            "<html><center><b>TOTAL SCORE</b><br><font size='6'>"
            + score + "</font></center></html>"
        );

        highScoreLabel.setText(
            "<html><center><b>BEST ROUND</b><br><font size='6'>"
            + highScore + "</font></center></html>"
        );
    }

    private JLabel createStatLabel(String heading, String value) {

        JLabel label = new JLabel(
            "<html><center><b>" + heading
            + "</b><br><font size='6'>" + value
            + "</font></center></html>",
            SwingConstants.CENTER
        );

        label.setOpaque(true);
        label.setBackground(WHITE);
        label.setForeground(NAVY);
        label.setBorder(
            BorderFactory.createLineBorder(
                new Color(215, 225, 235), 1
            )
        );

        return label;
    }

    private void styleButton(JButton button, Color color) {

        button.setBackground(color);
        button.setForeground(WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public NumberGuessingGameGUI() {
        this("Guest");
    }

    private void startNewGame() {

        number = random.nextInt(100) + 1;

        String difficulty = (String) difficultyBox.getSelectedItem();

        if ("Easy".equals(difficulty)) {
            attempts = 10;
        } else if ("Hard".equals(difficulty)) {
            attempts = 5;
        } else {
            attempts = 7;
        }

        maxAttempts = attempts;
        roundScore = 0;
        roundSaved = false;

        guessField.setText("");
        guessField.setEnabled(true);
        guessButton.setEnabled(true);

        messageLabel.setText("Welcome! Enter your first guess.");
        messageLabel.setForeground(NAVY);

        attemptsLabel.setText("Attempts remaining: " + attempts);
    }

    private void checkGuess() {

        String input = guessField.getText().trim();

        if (!input.matches("\\d+")) {
            messageLabel.setText("Please enter a valid number!");
            return;
        }

        int guess;

        try {
            guess = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            messageLabel.setText("Please enter a valid number!");
            return;
        }

        if (guess < 1 || guess > 100) {
            messageLabel.setText("Enter a number from 1 to 100!");
            return;
        }

        attempts--;

        if (guess == number) {

            String difficulty =
                (String) difficultyBox.getSelectedItem();

            int basePoints;
            int bonusPerAttempt;

            if ("Easy".equals(difficulty)) {
                basePoints = 10;
                bonusPerAttempt = 2;
            } else if ("Medium".equals(difficulty)) {
                basePoints = 20;
                bonusPerAttempt = 3;
            } else {
                basePoints = 30;
                bonusPerAttempt = 5;
            }

            roundScore = basePoints + (attempts * bonusPerAttempt);

            score += roundScore;

            if (roundScore > highScore) {
                highScore = roundScore;
            }

            messageLabel.setText("Correct! You Won!");
            messageLabel.setForeground(new Color(0, 130, 90));

            updateScoreLabels();

            endRound("Won");

        } else if (guess < number) {

            messageLabel.setText("Too Low! Try Higher.");
            messageLabel.setForeground(new Color(0, 110, 160));

        } else {

            messageLabel.setText("Too High! Try Lower.");
            messageLabel.setForeground(new Color(190, 105, 20));
        }

        attemptsLabel.setText("Attempts remaining: " + attempts);

        if (attempts == 0 && guess != number) {

            messageLabel.setText(
                "You Lost! Correct number was: " + number
            );
            messageLabel.setForeground(new Color(190, 55, 55));

            endRound("Lost");
        }

        guessField.setText("");
    }

    private void endRound(String result) {

        guessField.setEnabled(false);
        guessButton.setEnabled(false);

        if (!roundSaved) {

            roundSaved = true;

            int attemptsUsed = maxAttempts - attempts;

            boolean saved = scoreService.saveGameResult(
                username,
                (String) difficultyBox.getSelectedItem(),
                roundScore,
                attemptsUsed,
                result
            );

            if (saved) {
                JOptionPane.showMessageDialog(
                    this,
                    "Game result saved successfully!\n"
                    + "Round Score: " + roundScore
                );
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Game finished, but result could not be saved."
                );
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new NumberGuessingGameGUI("Guest")
        );
    }
}