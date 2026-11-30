package dao;

import database.DBConnection;
import model.Transaction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    public void saveTransaction() {
        System.out.println("Transaction saved");
    }

    public void saveTransaction(String accountNumber, double amount, String transactionType) {
        String sql = "INSERT INTO `Transaction` (accountNumber, amount, transactionType, transactionDate) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, accountNumber);
            ps.setDouble(2, amount);
            ps.setString(3, transactionType);
            ps.setString(4, LocalDate.now().toString());
            ps.executeUpdate();
            System.out.println("Transaction saved: " + transactionType + " " + amount + " on " + accountNumber);
        } catch (SQLException e) {
            System.out.println("Error saving transaction: " + e.getMessage());
        }
    }

    public List<Transaction> findAll() {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT transactionId, accountNumber, amount, transactionType, transactionDate " +
                     "FROM `Transaction` ORDER BY transactionId DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                transactions.add(new Transaction(
                        rs.getInt("transactionId"),
                        rs.getString("accountNumber"),
                        rs.getDouble("amount"),
                        rs.getString("transactionType"),
                        rs.getString("transactionDate")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error loading transactions: " + e.getMessage());
        }
        return transactions;
    }

    public List<Transaction> findByAccountNumber(String accountNumber) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT transactionId, accountNumber, amount, transactionType, transactionDate " +
                     "FROM `Transaction` WHERE accountNumber = ? ORDER BY transactionId DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    transactions.add(new Transaction(
                            rs.getInt("transactionId"),
                            rs.getString("accountNumber"),
                            rs.getDouble("amount"),
                            rs.getString("transactionType"),
                            rs.getString("transactionDate")
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error loading transactions for account: " + e.getMessage());
        }
        return transactions;
    }
}
