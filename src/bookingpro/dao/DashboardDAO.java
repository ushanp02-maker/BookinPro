package bookingpro.dao;

import bookingpro.database.DatabaseConnection;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DashboardDAO {

    public int count(String sql) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            return result.next() ? result.getInt(1) : 0;
        }
    }

    public BigDecimal totalRevenue() throws SQLException {
        String sql = """
                SELECT COALESCE(SUM(amount), 0)
                FROM payments WHERE payment_status = 'PAID'
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            return result.next() ? result.getBigDecimal(1) : BigDecimal.ZERO;
        }
    }

    public List<Object[]> recentBookings() throws SQLException {
        String sql = """
                SELECT b.booking_id, c.full_name, r.room_number,
                       b.check_in_date, b.check_out_date,
                       b.total_amount, b.status
                FROM bookings b
                JOIN customers c ON b.customer_id = c.customer_id
                JOIN rooms r ON b.room_id = r.room_id
                ORDER BY b.created_at DESC
                LIMIT 10
                """;

        List<Object[]> rows = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                rows.add(new Object[]{
                    result.getInt("booking_id"),
                    result.getString("full_name"),
                    result.getString("room_number"),
                    result.getDate("check_in_date"),
                    result.getDate("check_out_date"),
                    result.getBigDecimal("total_amount"),
                    result.getString("status")
                });
            }
        }
        return rows;
    }
}
