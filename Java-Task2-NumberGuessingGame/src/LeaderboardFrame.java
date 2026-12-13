import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class LeaderboardFrame extends JFrame {

    public LeaderboardFrame() {

        setTitle("GUESS MASTER - Leaderboard");
        setSize(750, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columns = {
            "Rank", "Username", "Games Played",
            "Wins", "Total Score"
        };

        DefaultTableModel model =
            new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        JLabel heading = new JLabel(
            "GUESS MASTER LEADERBOARD",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBorder(
            BorderFactory.createEmptyBorder(18, 10, 18, 10)
        );

        add(heading, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadLeaderboard(model);

        setVisible(true);
    }

    private void loadLeaderboard(DefaultTableModel model) {

        String sql =
            "SELECT username, COUNT(*) AS games_played, "
            + "SUM(CASE WHEN result = 'Won' THEN 1 ELSE 0 END) AS wins, "
            + "SUM(score) AS total_score "
            + "FROM game_history "
            + "GROUP BY username "
            + "ORDER BY total_score DESC, wins DESC "
            + "LIMIT 20";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(
                    this, "Database connection failed."
                );
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                int rank = 1;

                while (rs.next()) {

                    model.addRow(new Object[] {
                        rank++,
                        rs.getString("username"),
                        rs.getInt("games_played"),
                        rs.getInt("wins"),
                        rs.getInt("total_score")
                    });
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load leaderboard: " + e.getMessage()
            );
        }
    }
}