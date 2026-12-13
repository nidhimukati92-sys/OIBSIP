import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ScoreHistoryFrame extends JFrame {

    private String username;

    public ScoreHistoryFrame(String username) {

        this.username = username;

        setTitle("GUESS MASTER - Score History");
        setSize(750, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columns = {
            "Difficulty", "Score", "Attempts Used",
            "Result", "Played At"
        };

        DefaultTableModel model =
            new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        JTable table = new JTable(model);
        table.setRowHeight(28);

        JLabel heading = new JLabel(
            "Game History - " + username,
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        add(heading, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadHistory(model);

        setVisible(true);
    }

    private void loadHistory(DefaultTableModel model) {

        String sql = "SELECT difficulty, score, attempts_used, "
                   + "result, played_at FROM game_history "
                   + "WHERE username = ? "
                   + "ORDER BY played_at DESC";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(
                    this, "Database connection failed."
                );
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, username);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        model.addRow(new Object[] {
                            rs.getString("difficulty"),
                            rs.getInt("score"),
                            rs.getInt("attempts_used"),
                            rs.getString("result"),
                            rs.getTimestamp("played_at")
                        });
                    }
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load history: " + e.getMessage()
            );
        }
    }
}

