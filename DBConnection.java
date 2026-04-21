import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/canteen_db", "root", "4141"
            );
        } catch (Exception e) {
            throw new RuntimeException("DB Connection Failed: " + e.getMessage());
        }
    }
}
