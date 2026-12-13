import java.sql.*;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class AuthService {

    private static final int ITERATIONS = 65536;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    private final SecureRandom random = new SecureRandom();

    public String register(String username, char[] password) {

        username = username.trim();

        if (!username.matches("[a-zA-Z0-9_]{3,20}")) {
            return "Username must be 3-20 characters and contain only letters, numbers or underscore.";
        }

        if (password == null || password.length < 8) {
            return "Password must contain at least 8 characters.";
        }

        byte[] salt = new byte[SALT_LENGTH];
        random.nextBytes(salt);

        try {
            byte[] hash = hashPassword(password, salt);

            String sql = "INSERT INTO users "
                    + "(username, password_hash, salt) "
                    + "VALUES (?, ?, ?)";

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) {
                    return "Database connection failed.";
                }

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setString(1, username);
                    ps.setString(2,
                        Base64.getEncoder().encodeToString(hash));
                    ps.setString(3,
                        Base64.getEncoder().encodeToString(salt));

                    ps.executeUpdate();

                    return "SUCCESS";
                }
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            return "Username already exists. Choose another.";

        } catch (Exception e) {
            return "Registration failed: " + e.getMessage();
        }
    }

    public boolean login(String username, char[] password) {

        if (username == null || password == null) {
            return false;
        }

        String sql = "SELECT password_hash, salt "
                + "FROM users WHERE username = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, username.trim());

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        byte[] storedHash = Base64.getDecoder()
                                .decode(rs.getString("password_hash"));

                        byte[] salt = Base64.getDecoder()
                                .decode(rs.getString("salt"));

                        byte[] enteredHash = hashPassword(password, salt);

                        return java.security.MessageDigest.isEqual(
                                storedHash, enteredHash);
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
        }

        return false;
    }

    private byte[] hashPassword(char[] password, byte[] salt)
            throws Exception {

        PBEKeySpec spec = new PBEKeySpec(
                password, salt, ITERATIONS, KEY_LENGTH);

        try {
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256");

            return factory.generateSecret(spec).getEncoded();

        } finally {
            spec.clearPassword();
        }
    }
}