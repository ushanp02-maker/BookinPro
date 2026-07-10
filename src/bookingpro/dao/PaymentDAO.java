package bookingpro.dao;

import bookingpro.database.DatabaseConnection;
import bookingpro.model.Payment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    public List<Object[]> findAllRows() throws SQLException {
        String sql = """
                SELECT p.payment_id, p.booking_id, c.full_name,
                       p.amount, p.payment_date, p.payment_method,
                       p.payment_status, p.reference_number
                FROM payments p
                JOIN bookings b ON p.booking_id = b.booking_id
                JOIN customers c ON b.customer_id = c.customer_id
                ORDER BY p.payment_id DESC
                """;

        List<Object[]> rows = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                rows.add(new Object[]{
                    result.getInt("payment_id"),
                    result.getInt("booking_id"),
                    result.getString("full_name"),
                    result.getBigDecimal("amount"),
                    result.getDate("payment_date"),
                    result.getString("payment_method"),
                    result.getString("payment_status"),
                    result.getString("reference_number")
                });
            }
        }
        return rows;
    }

    public boolean insert(Payment payment) throws SQLException {
        String sql = """
                INSERT INTO payments(booking_id, amount, payment_date,
                                     payment_method, payment_status,
                                     reference_number)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, payment.getBookingId());
            statement.setBigDecimal(2, payment.getAmount());
            statement.setDate(3, Date.valueOf(payment.getPaymentDate()));
            statement.setString(4, payment.getPaymentMethod());
            statement.setString(5, payment.getPaymentStatus());
            statement.setString(6, payment.getReferenceNumber());
            return statement.executeUpdate() == 1;
        }
    }
}
