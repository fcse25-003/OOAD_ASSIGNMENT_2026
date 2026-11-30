import database.DBConnection;

public class TestConnection {

    public static void main(String[] args) {
        try {
            DBConnection.initializeDatabase();
            if (DBConnection.getConnection() != null) {
                System.out.println("Database Connected: " + DBConnection.getDatabaseMode());
            }
        } catch (Exception e) {
            System.out.println("Connection Error: " + e.getMessage());
        }
    }
}