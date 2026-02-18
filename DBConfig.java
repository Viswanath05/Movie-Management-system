package moviemanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConfig {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/moviemanagement";
        String user = "root";
        String password = "sona123"; // your MySQL password

        return DriverManager.getConnection(url, user, password);
    }
}