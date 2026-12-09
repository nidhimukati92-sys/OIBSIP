import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ProfileFrame extends JFrame {

    private final String username;

    private final Color NAVY = new Color(18, 32, 55);
    private final Color TEAL = new Color(0, 150, 136);
    private final Color LIGHT = new Color(245, 248, 252);

    public ProfileFrame(String username) {

        this.username = username;

        setTitle("GUESS MASTER - My Profile");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(LIGHT);

        JLabel heading = new JLabel(
            "MY GAMING PROFILE",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(Color.WHITE);
        heading.setOpaque(true);
        heading.setBackground(NAVY);
        heading.setBorder(
            BorderFactory.createEmptyBorder(25, 10, 25, 10)
        );

        JLabel userLabel = new JLabel(
            "Player: " + username,
            SwingConstants.CENTER
        );

        userLabel.setFont(new Font("Arial", Font.BOLD, 20));
        userLabel.setForeground(NAVY);
        userLabel.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 15, 10)
        );

        JPanel statsPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        statsPanel.setBackground(LIGHT);
        statsPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 35, 25, 35)
        );

        JLabel gamesLabel = createStatCard("GAMES PLAYED", "0");
        JLabel winsLabel = createStatCard("TOTAL WINS", "0");
        JLabel lossesLabel = createStatCard("TOTAL LOSSES", "0");
        JLabel totalScoreLabel = createStatCard("TOTAL SCORE", "0");
        JLabel bestScoreLabel = createStatCard("BEST ROUND", "0");
        JLabel winRateLabel = createStatCard("WIN RATE", "0%");

        statsPanel.add(gamesLabel);
        statsPanel.add(winsLabel);
        statsPanel.add(lossesLabel);
        statsPanel.add(totalScoreLabel);
        statsPanel.add(bestScoreLabel);
        statsPanel.add(winRateLabel);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(LIGHT);
        centerPanel.add(userLabel, BorderLayout.NORTH);
        centerPanel.add(statsPanel, BorderLayout.CENTER);

        mainPanel.add(heading, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        loadProfile(
            gamesLabel,
            winsLabel,
            lossesLabel,
            totalScoreLabel,
            bestScoreLabel,
            winRateLabel
        );

        setVisible(true);
    }

    private JLabel createStatCard(String heading, String value) {

        JLabel label = new JLabel(
            "<html><center><b>" + heading
            + "</b><br><font size='6'>" + value
            + "</font></center></html>",
            SwingConstants.CENTER
        );

        label.setOpaque(true);
        label.setBackground(Color.WHITE);
        label.setForeground(NAVY);
        label.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(215, 225, 235)
                ),
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
            )
        );

        return label;
    }

    private void loadProfile(
        JLabel gamesLabel,
        JLabel winsLabel,
        JLabel lossesLabel,
        JLabel totalScoreLabel,
        JLabel bestScoreLabel,
        JLabel winRateLabel
    ) {

        String sql =
            "SELECT COUNT(*) AS total_games, "
            + "SUM(CASE WHEN result = 'Won' THEN 1 ELSE 0 END) AS wins, "
            + "SUM(CASE WHEN result = 'Lost' THEN 1 ELSE 0 END) AS losses, "
            + "COALESCE(SUM(score), 0) AS total_score, "
            + "COALESCE(MAX(score), 0) AS best_score "
            + "FROM game_history WHERE username = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Database connection failed."
                );
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, username);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        int games = rs.getInt("total_games");
                        int wins = rs.getInt("wins");
                        int losses = rs.getInt("losses");
                        int totalScore = rs.getInt("total_score");
                        int bestScore = rs.getInt("best_score");

                        double winRate = games == 0
                            ? 0
                            : (wins * 100.0) / games;

                        gamesLabel.setText(
                            createCardText("GAMES PLAYED", games)
                        );

                        winsLabel.setText(
                            createCardText("TOTAL WINS", wins)
                        );

                        lossesLabel.setText(
                            createCardText("TOTAL LOSSES", losses)
                        );

                        totalScoreLabel.setText(
                            createCardText("TOTAL SCORE", totalScore)
                        );

                        bestScoreLabel.setText(
                            createCardText("BEST ROUND", bestScore)
                        );

                        winRateLabel.setText(
                            createCardText(
                                "WIN RATE",
                                String.format("%.1f%%", winRate)
                            )
                        );
                    }
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load profile: " + e.getMessage()
            );
        }
    }

    private String createCardText(String heading, Object value) {

        return "<html><center><b>" + heading
            + "</b><br><font size='6'>" + value
            + "</font></center></html>";
    }
}