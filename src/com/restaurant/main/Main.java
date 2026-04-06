package com.restaurant.main;

import com.restaurant.db.DatabaseConnection;
import com.restaurant.ui.SplashScreen;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Initialize the database and seed basic data
        DatabaseConnection.initializeDatabase();
        
        // Start the application GUI
        SwingUtilities.invokeLater(() -> {
            new SplashScreen().setVisible(true);
        });
    }
}
