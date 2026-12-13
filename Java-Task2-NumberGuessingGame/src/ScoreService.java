import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ScoreService {

    public boolean saveGameResult(
            String username,
            String difficulty,
            int score,
            int attemptsUsed,
            String result) {

        String sql = "INSERT INTO game_history "
                + "(username, difficulty, score, attempts_used, result) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed.");
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, username);
                ps.setString(2, difficulty);
                ps.setInt(3, score);
                ps.setInt(4, attemptsUsed);
                ps.setString(5, result);

                int rows = ps.executeUpdate();

                return rows > 0;
            }

        } catch (SQLException e) {
            System.out.println("Unable to save game result: "
                    + e.getMessage());
            return false;
        }
    }
}
