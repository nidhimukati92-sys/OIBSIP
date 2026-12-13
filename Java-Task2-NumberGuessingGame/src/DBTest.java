import java.sql.Connection;

public class DBTest {

    public static void main(String[] args) {

        Connection connection = DBConnection.getConnection();

        if (connection != null) {
            System.out.println("GUESS MASTER Database Connected Successfully!");

            try {
                connection.close();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } else {
            System.out.println("Database Connection Failed!");
        }
    }
}