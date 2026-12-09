import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/guess_master";

    private static final String USER = "root";

    // Enter the same MySQL root password used in your Railway project.
    private static final String PASSWORD = "root";

    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                URL, USER, PASSWORD
            );

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database connection failed: "
                    + e.getMessage());
            return null;
        }
    }
}