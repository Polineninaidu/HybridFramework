package DataBaseUtils;

import java.sql.*;

public class DataBaseStorage {

    private static final String JDBC_URL = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, "sa", "");
    }

    public static void createSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS users (id INT PRIMARY KEY, name VARCHAR(255))";

        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("✅ Table created.");
        }
    }

    public static void insertSampleData() throws SQLException {
        String sql = "INSERT INTO users (id, name) VALUES (1, 'Alice')";

        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("✅ Sample data inserted.");
        }
    }

    public static void printUsers() throws SQLException {
        String sql = "SELECT * FROM users";

        try (Connection conn = connect(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("User: " + rs.getInt("id") + ", " + rs.getString("name"));
            }
        }
    }
}
