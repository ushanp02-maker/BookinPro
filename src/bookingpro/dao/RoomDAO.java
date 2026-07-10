package bookingpro.dao;

import bookingpro.database.DatabaseConnection;
import bookingpro.model.Room;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomDAO {

    public List<Room> findAll() throws SQLException {
        String sql = """
                SELECT r.room_id, r.room_number, rt.type_name,
                       r.floor_number, r.capacity, r.price_per_night,
                       r.status, r.description
                FROM rooms r
                JOIN room_types rt ON r.room_type_id = rt.room_type_id
                ORDER BY r.room_number
                """;

        List<Room> rooms = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                rooms.add(mapRoom(result));
            }
        }
        return rooms;
    }

    public List<Room> search(String keyword, String type, String status)
            throws SQLException {

        String sql = """
                SELECT r.room_id, r.room_number, rt.type_name,
                       r.floor_number, r.capacity, r.price_per_night,
                       r.status, r.description
                FROM rooms r
                JOIN room_types rt ON r.room_type_id = rt.room_type_id
                WHERE (? = '' OR r.room_number LIKE ?)
                  AND (? = '' OR rt.type_name = ?)
                  AND (? = '' OR r.status = ?)
                ORDER BY r.room_number
                """;

        List<Room> rooms = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, keyword);
            statement.setString(2, "%" + keyword + "%");
            statement.setString(3, type);
            statement.setString(4, type);
            statement.setString(5, status);
            statement.setString(6, status);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    rooms.add(mapRoom(result));
                }
            }
        }
        return rooms;
    }

    public List<String> findRoomTypes() throws SQLException {
        String sql = "SELECT type_name FROM room_types ORDER BY type_name";
        List<String> types = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                types.add(result.getString("type_name"));
            }
        }
        return types;
    }

    public int findRoomTypeId(String typeName) throws SQLException {
        String sql = "SELECT room_type_id FROM room_types WHERE type_name = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, typeName);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return result.getInt("room_type_id");
                }
            }
        }
        throw new SQLException("Room type was not found.");
    }

    public boolean insert(Room room) throws SQLException {
        String sql = """
                INSERT INTO rooms(room_number, room_type_id, floor_number,
                                  capacity, price_per_night, status, description)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, room.getRoomNumber());
            statement.setInt(2, findRoomTypeId(room.getRoomType()));
            statement.setInt(3, room.getFloorNumber());
            statement.setInt(4, room.getCapacity());
            statement.setBigDecimal(5, room.getPricePerNight());
            statement.setString(6, room.getStatus());
            statement.setString(7, room.getDescription());
            return statement.executeUpdate() == 1;
        }
    }

    public boolean update(Room room) throws SQLException {
        String sql = """
                UPDATE rooms
                SET room_number = ?, room_type_id = ?, floor_number = ?,
                    capacity = ?, price_per_night = ?, status = ?, description = ?
                WHERE room_id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, room.getRoomNumber());
            statement.setInt(2, findRoomTypeId(room.getRoomType()));
            statement.setInt(3, room.getFloorNumber());
            statement.setInt(4, room.getCapacity());
            statement.setBigDecimal(5, room.getPricePerNight());
            statement.setString(6, room.getStatus());
            statement.setString(7, room.getDescription());
            statement.setInt(8, room.getRoomId());
            return statement.executeUpdate() == 1;
        }
    }

    public boolean delete(int roomId) throws SQLException {
        String sql = "DELETE FROM rooms WHERE room_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, roomId);
            return statement.executeUpdate() == 1;
        }
    }

    private Room mapRoom(ResultSet result) throws SQLException {
        return new Room(
                result.getInt("room_id"),
                result.getString("room_number"),
                result.getString("type_name"),
                result.getInt("floor_number"),
                result.getInt("capacity"),
                result.getBigDecimal("price_per_night"),
                result.getString("status"),
                result.getString("description")
        );
    }
}
