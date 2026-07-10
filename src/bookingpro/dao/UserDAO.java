package bookingpro.dao;

import bookingpro.database.DatabaseConnection;
import bookingpro.model.User;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.*;

public class UserDAO {

    public User login(String username, String password) throws SQLException {
        String sql = """
                SELECT user_id, full_name, username, role, is_active
                FROM users
                WHERE username = ? AND password_hash = ? AND is_active = 1
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, hashPassword(password));

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    User user = new User();
                    user.setUserId(result.getInt("user_id"));
                    user.setFullName(result.getString("full_name"));
                    user.setUsername(result.getString("username"));
                    user.setRole(result.getString("role"));
                    user.setActive(result.getBoolean("is_active"));
                    return user;
                }
            }
        }
        return null;
    }

    public boolean register(User user) throws SQLException {
        String sql = """
                INSERT INTO users(full_name, username, password_hash, role, is_active)
                VALUES (?, ?, ?, 'STAFF', 1)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, user.getFullName());
            statement.setString(2, user.getUsername());
            statement.setString(3, hashPassword(user.getPassword()));
            return statement.executeUpdate() == 1;
        }
    }

    public boolean usernameExists(String username) throws SQLException {
        String sql = "SELECT 1 FROM users WHERE username = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }
        }
    }

    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder builder = new StringBuilder();
            for (byte value : bytes) {
                builder.append(String.format("%02x", value));
            }
            return builder.toString();
        } catch (Exception exception) {
            throw new IllegalStateException("Password hashing failed.", exception);
        }
    }
}
