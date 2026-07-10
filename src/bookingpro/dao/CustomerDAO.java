package bookingpro.dao;

import bookingpro.database.DatabaseConnection;
import bookingpro.model.Customer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    public List<Customer> findAll() throws SQLException {
        String sql = """
                SELECT customer_id, full_name, nic_passport, phone, email, address
                FROM customers ORDER BY full_name
                """;

        List<Customer> customers = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                customers.add(new Customer(
                        result.getInt("customer_id"),
                        result.getString("full_name"),
                        result.getString("nic_passport"),
                        result.getString("phone"),
                        result.getString("email"),
                        result.getString("address")
                ));
            }
        }
        return customers;
    }

    public boolean insert(Customer customer) throws SQLException {
        String sql = """
                INSERT INTO customers(full_name, nic_passport, phone, email, address)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, customer.getFullName());
            statement.setString(2, customer.getNicPassport());
            statement.setString(3, customer.getPhone());
            statement.setString(4, customer.getEmail());
            statement.setString(5, customer.getAddress());
            return statement.executeUpdate() == 1;
        }
    }

    public boolean update(Customer customer) throws SQLException {
        String sql = """
                UPDATE customers
                SET full_name = ?, nic_passport = ?, phone = ?, email = ?, address = ?
                WHERE customer_id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, customer.getFullName());
            statement.setString(2, customer.getNicPassport());
            statement.setString(3, customer.getPhone());
            statement.setString(4, customer.getEmail());
            statement.setString(5, customer.getAddress());
            statement.setInt(6, customer.getCustomerId());
            return statement.executeUpdate() == 1;
        }
    }

    public boolean delete(int customerId) throws SQLException {
        String sql = "DELETE FROM customers WHERE customer_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, customerId);
            return statement.executeUpdate() == 1;
        }
    }
}
