
import utils.DatabaseManager;

public class DatabaseTest {

    public static void main(String[] args) {

        // Test SQLite connection
        boolean connected = DatabaseManager.testConnection();

        // Create database tables
        if (connected) {
            DatabaseManager.initializeDatabase();
        }
    }
}
