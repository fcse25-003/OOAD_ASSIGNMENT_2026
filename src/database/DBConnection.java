package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {

    private static final String MYSQL_URL =
            "jdbc:mysql://localhost:3306/bankingdb?createDatabaseIfNotExist=true&connectTimeout=1500&socketTimeout=5000";
    private static final String MYSQL_USERNAME = "root";
    private static final String MYSQL_PASSWORD = "";

    private static final String SQLITE_URL = "jdbc:sqlite:bankingdb.db";

    private static boolean checkedMySQL = false;
    private static boolean useSqlite = false;
    private static boolean initialized = false;

    public static Connection getConnection() throws SQLException {
        Connection conn;

        if (!checkedMySQL) {
            checkedMySQL = true;
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                DriverManager.setLoginTimeout(2);
                conn = DriverManager.getConnection(MYSQL_URL, MYSQL_USERNAME, MYSQL_PASSWORD);
                useSqlite = false;
                System.out.println("Connected to MySQL database.");
                return conn;
            } catch (Exception e) {
                useSqlite = true;
                System.out.println("MySQL not available, using local SQLite database (bankingdb.db).");
            }
        }

        if (useSqlite) {
            try {
                Class.forName("org.sqlite.JDBC");
            } catch (ClassNotFoundException e) {
                throw new SQLException("SQLite Driver Not Found", e);
            }
            conn = DriverManager.getConnection(SQLITE_URL);
            try (Statement st = conn.createStatement()) {
                st.execute("PRAGMA foreign_keys = ON");
            }
            return conn;
        }

        return DriverManager.getConnection(MYSQL_URL, MYSQL_USERNAME, MYSQL_PASSWORD);
    }

    public static void initializeDatabase() {
        if (initialized) {
            return;
        }

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            if (useSqlite) {
                stmt.execute(
                        "CREATE TABLE IF NOT EXISTS Customer (" +
                        "customerId INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "firstName VARCHAR(50) NOT NULL, " +
                        "surname VARCHAR(50) NOT NULL, " +
                        "address VARCHAR(100), " +
                        "phoneNumber VARCHAR(20))"
                );
                stmt.execute(
                        "CREATE TABLE IF NOT EXISTS Account (" +
                        "accountNumber VARCHAR(20) PRIMARY KEY, " +
                        "balance DOUBLE NOT NULL, " +
                        "branch VARCHAR(50), " +
                        "customerId INT, " +
                        "accountType VARCHAR(20) NOT NULL, " +
                        "companyName VARCHAR(100), " +
                        "companyAddress VARCHAR(100), " +
                        "FOREIGN KEY (customerId) REFERENCES Customer(customerId))"
                );
                stmt.execute(
                        "CREATE TABLE IF NOT EXISTS `Transaction` (" +
                        "transactionId INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "accountNumber VARCHAR(20), " +
                        "amount DOUBLE NOT NULL, " +
                        "transactionType VARCHAR(20) NOT NULL, " +
                        "transactionDate DATE, " +
                        "FOREIGN KEY (accountNumber) REFERENCES Account(accountNumber))"
                );
            } else {
                stmt.execute(
                        "CREATE TABLE IF NOT EXISTS Customer (" +
                        "customerId INT AUTO_INCREMENT PRIMARY KEY, " +
                        "firstName VARCHAR(50) NOT NULL, " +
                        "surname VARCHAR(50) NOT NULL, " +
                        "address VARCHAR(100), " +
                        "phoneNumber VARCHAR(20))"
                );
                stmt.execute(
                        "CREATE TABLE IF NOT EXISTS Account (" +
                        "accountNumber VARCHAR(20) PRIMARY KEY, " +
                        "balance DOUBLE NOT NULL, " +
                        "branch VARCHAR(50), " +
                        "customerId INT, " +
                        "accountType VARCHAR(20) NOT NULL, " +
                        "companyName VARCHAR(100), " +
                        "companyAddress VARCHAR(100), " +
                        "FOREIGN KEY (customerId) REFERENCES Customer(customerId))"
                );
                stmt.execute(
                        "CREATE TABLE IF NOT EXISTS `Transaction` (" +
                        "transactionId INT AUTO_INCREMENT PRIMARY KEY, " +
                        "accountNumber VARCHAR(20), " +
                        "amount DOUBLE NOT NULL, " +
                        "transactionType VARCHAR(20) NOT NULL, " +
                        "transactionDate DATE, " +
                        "FOREIGN KEY (accountNumber) REFERENCES Account(accountNumber))"
                );
            }

            // Ensure older existing tables get new columns if needed
            addColumnIfMissing(stmt, "ALTER TABLE Account ADD COLUMN accountType VARCHAR(20)");
            addColumnIfMissing(stmt, "ALTER TABLE Account ADD COLUMN companyName VARCHAR(100)");
            addColumnIfMissing(stmt, "ALTER TABLE Account ADD COLUMN companyAddress VARCHAR(100)");

            initialized = true;
            System.out.println("Database tables verified (" + getDatabaseMode() + ").");
        } catch (SQLException e) {
            System.out.println("Database initialization error: " + e.getMessage());
        }
    }

    private static void addColumnIfMissing(Statement stmt, String alterSql) {
        try {
            stmt.execute(alterSql);
        } catch (SQLException ignored) {
            // Column already exists
        }
    }

    public static String getDatabaseMode() {
        return useSqlite ? "SQLite (bankingdb.db)" : "MySQL (bankingdb)";
    }
}