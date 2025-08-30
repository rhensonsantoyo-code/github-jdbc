package jm.task.core.jdbc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Util {
    // Adjust these to your local DB settings
    private static final String URL =
            "jdbc:mysql://localhost:3306/pp_1_1_4?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "root";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    // Centralized connection factory
    public static Connection getConnection() {
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            // Do not throw checked exceptions further up; keep DB exceptions handled here/DAO layer
            throw new RuntimeException("Failed to obtain DB connection", e);
        }
    }
}