package bookingpro.dao;

import bookingpro.database.DatabaseConnection;
import bookingpro.model.Booking;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public List<Object[]> findAllRows() throws SQLException {
        String sql = """
                SELECT b.booking_id, c.full_name, r.room_number,
                       b.check_in_date, b.check_out_date, b.guest_count,
                       b.total_amount, b.status
                FROM bookings b
                JOIN customers c ON b.customer_id = c.customer_id
                JOIN rooms r ON b.room_id = r.room_id
                ORDER BY b.booking_id DESC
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
                    result.getInt("guest_count"),
                    result.getBigDecimal("total_amount"),
                    result.getString("status")
                });
            }
        }
        return rows;
    }

    public boolean insert(Booking booking) throws SQLException {
        String sql = """
                INSERT INTO bookings(customer_id, room_id, check_in_date,
                                     check_out_date, guest_count, total_amount,
                                     status, special_request)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, booking.getCustomerId());
            statement.setInt(2, booking.getRoomId());
            statement.setDate(3, Date.valueOf(booking.getCheckInDate()));
            statement.setDate(4, Date.valueOf(booking.getCheckOutDate()));
            statement.setInt(5, booking.getGuestCount());
            statement.setBigDecimal(6, booking.getTotalAmount());
            statement.setString(7, booking.getStatus());
            statement.setString(8, booking.getSpecialRequest());
            return statement.executeUpdate() == 1;
        }
    }
}
