package dao;

import database.DBConnection;
import model.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    public void save(Customer customer) {
        String sql = "INSERT INTO Customer (firstName, surname, address, phoneNumber) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, customer.getFirstName());
            ps.setString(2, customer.getSurname());
            ps.setString(3, customer.getAddress());
            ps.setString(4, customer.getPhoneNumber());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    customer.setCustomerId(keys.getInt(1));
                }
            }
            System.out.println("Customer saved to database (ID: " + customer.getCustomerId() + ")");
        } catch (SQLException e) {
            System.out.println("Error saving customer: " + e.getMessage());
            throw new RuntimeException("Could not save customer: " + e.getMessage(), e);
        }
    }

    public List<Customer> findAll() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT customerId, firstName, surname, address, phoneNumber FROM Customer ORDER BY customerId";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                customers.add(new Customer(
                        rs.getInt("customerId"),
                        rs.getString("firstName"),
                        rs.getString("surname"),
                        rs.getString("address"),
                        rs.getString("phoneNumber")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error loading customers: " + e.getMessage());
        }
        return customers;
    }

    public void update(Customer customer) {
        String sql = "UPDATE Customer SET firstName = ?, surname = ?, address = ?, phoneNumber = ? WHERE customerId = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, customer.getFirstName());
            ps.setString(2, customer.getSurname());
            ps.setString(3, customer.getAddress());
            ps.setString(4, customer.getPhoneNumber());
            ps.setInt(5, customer.getCustomerId());
            ps.executeUpdate();
            System.out.println("Customer updated");
        } catch (SQLException e) {
            System.out.println("Error updating customer: " + e.getMessage());
        }
    }

    public void delete(Customer customer) {
        String sql = "DELETE FROM Customer WHERE customerId = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, customer.getCustomerId());
            ps.executeUpdate();
            System.out.println("Customer deleted");
        } catch (SQLException e) {
            System.out.println("Error deleting customer: " + e.getMessage());
        }
    }

    public List<Customer> findBySurname(String surname) {
        List<Customer> matches = new ArrayList<>();
        String sql = "SELECT customerId, firstName, surname, address, phoneNumber FROM Customer WHERE surname LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + surname + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    matches.add(new Customer(
                            rs.getInt("customerId"),
                            rs.getString("firstName"),
                            rs.getString("surname"),
                            rs.getString("address"),
                            rs.getString("phoneNumber")
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error searching customer: " + e.getMessage());
        }
        return matches;
    }
}