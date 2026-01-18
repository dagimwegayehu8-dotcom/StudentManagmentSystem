package studentmanagementsystem.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/student_management",
                    "postgres",
                    "1234"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
