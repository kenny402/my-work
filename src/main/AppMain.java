package main;

import ui.LoginForm;
import utils.DBConnection;
import java.sql.Connection;

public class AppMain {
    public static void main(String[] args) {
        // Test DB connection first (optional)
        Connection conn = DBConnection.getConnection();
        if (conn != null) {
            System.out.println("🚀 Database connected successfully!");
        } else {
            System.out.println("⚠️ Database connection failed!");
        }
        DBConnection.closeConnection();

        // Launch AWT UI
        java.awt.EventQueue.invokeLater(() -> {
            new LoginForm();
        });
    }
}

