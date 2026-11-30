package dao;

import database.DBConnection;
import model.Account;
import model.ChequeAccount;
import model.Customer;
import model.InvestmentAccount;
import model.SavingsAccount;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    public void save(Account account) {
        String sql = "INSERT INTO Account (accountNumber, balance, branch, customerId, accountType, companyName, companyAddress) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, account.getAccountNumber());
            ps.setDouble(2, account.getBalance());
            ps.setString(3, account.getBranch());
            ps.setInt(4, account.getCustomer().getCustomerId());
            ps.setString(5, account.getAccountType());

            if (account instanceof ChequeAccount) {
                ChequeAccount cheque = (ChequeAccount) account;
                ps.setString(6, cheque.getCompanyName());
                ps.setString(7, cheque.getCompanyAddress());
            } else {
                ps.setString(6, null);
                ps.setString(7, null);
            }

            ps.executeUpdate();
            System.out.println("Account saved to database: " + account.getAccountNumber());
        } catch (SQLException e) {
            System.out.println("Error saving account: " + e.getMessage());
            throw new RuntimeException("Could not save account: " + e.getMessage(), e);
        }
    }

    public void update(Account account) {
        String sql = "UPDATE Account SET balance = ? WHERE accountNumber = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, account.getBalance());
            ps.setString(2, account.getAccountNumber());
            ps.executeUpdate();
            System.out.println("Account updated: " + account.getAccountNumber());
        } catch (SQLException e) {
            System.out.println("Error updating account: " + e.getMessage());
            throw new RuntimeException("Could not update account: " + e.getMessage(), e);
        }
    }

    public void delete(Account account) {
        String sql = "DELETE FROM Account WHERE accountNumber = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, account.getAccountNumber());
            ps.executeUpdate();
            System.out.println("Account deleted");
        } catch (SQLException e) {
            System.out.println("Error deleting account: " + e.getMessage());
        }
    }

    public Account findByAccountNumber(String accountNumber) {
        String sql = "SELECT a.accountNumber, a.balance, a.branch, a.customerId, a.accountType, a.companyName, a.companyAddress, " +
                     "c.firstName, c.surname, c.address, c.phoneNumber " +
                     "FROM Account a LEFT JOIN Customer c ON a.customerId = c.customerId " +
                     "WHERE a.accountNumber = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRowToAccount(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error finding account: " + e.getMessage());
        }
        return null;
    }

    public List<Account> findAll() {
        List<Account> accounts = new ArrayList<>();
        String sql = "SELECT a.accountNumber, a.balance, a.branch, a.customerId, a.accountType, a.companyName, a.companyAddress, " +
                     "c.firstName, c.surname, c.address, c.phoneNumber " +
                     "FROM Account a LEFT JOIN Customer c ON a.customerId = c.customerId " +
                     "ORDER BY a.accountNumber";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                accounts.add(mapRowToAccount(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }
        return accounts;
    }

    private Account mapRowToAccount(ResultSet rs) throws SQLException {
        Customer customer = new Customer(
                rs.getInt("customerId"),
                rs.getString("firstName"),
                rs.getString("surname"),
                rs.getString("address"),
                rs.getString("phoneNumber")
        );

        String accountNumber = rs.getString("accountNumber");
        double balance = rs.getDouble("balance");
        String branch = rs.getString("branch");
        String type = rs.getString("accountType");

        if ("Investment".equalsIgnoreCase(type)) {
            return new InvestmentAccount(accountNumber, balance, branch, customer, false);
        } else if ("Cheque".equalsIgnoreCase(type)) {
            String companyName = rs.getString("companyName");
            String companyAddress = rs.getString("companyAddress");
            return new ChequeAccount(accountNumber, balance, branch, customer, companyName, companyAddress);
        } else {
            return new SavingsAccount(accountNumber, balance, branch, customer);
        }
    }
}
