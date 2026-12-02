public class TestSQLite {
    public static void main(String[] args) {
        try {
            Class.forName("org.sqlite.JDBC");
            System.out.println("SQLITE DRIVER FOUND!");
        } catch (Exception e) {
            System.out.println("DRIVER NOT FOUND!");
            e.printStackTrace();
        }
    }
}