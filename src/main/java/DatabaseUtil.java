import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseUtil {
    private static final String DB_URL = "jdbc:h2:~/eventfinder_db";
    private static final String DB_USER = "sa";
    private static final String DB_PASSWORD = "";

    static {
        try {
            Class.forName("org.h2.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Database driver not found!");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public static void initDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Create table
            String createTableSQL = "CREATE TABLE IF NOT EXISTS EVENTS ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY,"
                    + "name VARCHAR(255) NOT NULL,"
                    + "city VARCHAR(255) NOT NULL,"
                    + "category VARCHAR(255) NOT NULL"
                    + ")";
            stmt.execute(createTableSQL);
            
            // Insert sample data if table is empty
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM EVENTS");
            if (rs.next() && rs.getInt(1) == 0) {
                stmt.execute("INSERT INTO EVENTS (name, city, category) VALUES ('Music Fest', 'Mumbai', 'Music')");
                stmt.execute("INSERT INTO EVENTS (name, city, category) VALUES ('Tech Meetup', 'Pune', 'Tech')");
                stmt.execute("INSERT INTO EVENTS (name, city, category) VALUES ('Cricket Match', 'Mumbai', 'Sports')");
                stmt.execute("INSERT INTO EVENTS (name, city, category) VALUES ('Startup Event', 'Pune', 'Business')");
            }
        } catch (SQLException e) {
            System.err.println("Error initializing database");
            e.printStackTrace();
        }
    }
}
