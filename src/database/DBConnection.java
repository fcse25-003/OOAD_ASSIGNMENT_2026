package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/bankingdb";

    private static final String USERNAME =
            "root";

    private static final String PASSWORD =
            "";

    public static Connection getConnection()
            throws SQLException {

        try {

            Class.forName(
                "com.mysql.cj.jdbc.Driver"
            );

            System.out.println(
                "MySQL Driver Loaded"
            );

        } catch (ClassNotFoundException e) {

            System.out.println(
                "MySQL Driver Not Found"
            );
        }

        return DriverManager.getConnection(
                URL,
                USERNAME,
                PASSWORD
        );
    }
}