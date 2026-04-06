package com.restaurant.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:restaurant.db";

    public static Connection getConnection() {
        try {
            Class.forName("org.sqlite.JDBC");
            return DriverManager.getConnection(URL);
        } catch (ClassNotFoundException e) {
            System.err.println("JDBC Driver not found: " + e.getMessage());
            return null;
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            return null;
        }
    }

    public static void initializeDatabase() {
        String[] tableQueries = {
            "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT UNIQUE, " +
                "password TEXT, " +
                "role TEXT CHECK(role IN ('customer','admin'))" +
            ");",
            "CREATE TABLE IF NOT EXISTS menu_items (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "category TEXT, " +
                "price REAL, " +
                "image_path TEXT, " +
                "description TEXT" +
            ");",
            "CREATE TABLE IF NOT EXISTS orders (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "user_id INTEGER, " +
                "total_amount REAL, " +
                "status TEXT CHECK(status IN ('pending','preparing','out for delivery','delivered')), " +
                "date TEXT, " +
                "address TEXT, " +
                "payment_method TEXT, " +
                "FOREIGN KEY(user_id) REFERENCES users(id)" +
            ");",
            "CREATE TABLE IF NOT EXISTS order_items (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "order_id INTEGER, " +
                "menu_item_id INTEGER, " +
                "quantity INTEGER, " +
                "price REAL, " +
                "FOREIGN KEY(order_id) REFERENCES orders(id), " +
                "FOREIGN KEY(menu_item_id) REFERENCES menu_items(id)" +
            ");",
            "CREATE TABLE IF NOT EXISTS feedback (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "user_id INTEGER, " +
                "menu_item_id INTEGER, " +
                "rating INTEGER, " +
                "comment TEXT, " +
                "FOREIGN KEY(user_id) REFERENCES users(id), " +
                "FOREIGN KEY(menu_item_id) REFERENCES menu_items(id)" +
            ");",
            "CREATE TABLE IF NOT EXISTS tables (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "table_number INTEGER, " +
                "capacity INTEGER" +
            ");",
            "CREATE TABLE IF NOT EXISTS bookings (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "user_id INTEGER, " +
                "table_id INTEGER, " +
                "date TEXT, " +
                "time TEXT, " +
                "people_count INTEGER, " +
                "FOREIGN KEY(user_id) REFERENCES users(id), " +
                "FOREIGN KEY(table_id) REFERENCES tables(id)" +
            ");"
        };
        
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            for (String query : tableQueries) {
                stmt.execute(query);
            }
            // Insert default admin if not exists
            stmt.execute("INSERT OR IGNORE INTO users (username, password, role) VALUES ('admin', 'admin123', 'admin')");
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("Database connected successfully!");
                initializeDatabase(); // ensure tables are created
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
