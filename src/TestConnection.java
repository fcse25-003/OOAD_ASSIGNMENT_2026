import database.DBConnection;

public class TestConnection {

    public static void main(String[] args) {

        try {

            if(DBConnection.getConnection() != null) {

                System.out.println(
                        "Database Connected"
                );
            }

        } catch(Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }
}