package com.restaurant.dao;

import com.restaurant.db.DatabaseConnection;
import com.restaurant.model.Table;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TableDAO {
    
    public List<Table> getAllTables() {
        List<Table> tables = new ArrayList<>();
        String query = "SELECT * FROM tables";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                tables.add(new Table(
                    rs.getInt("id"),
                    rs.getInt("table_number"),
                    rs.getInt("capacity")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tables;
    }

    public boolean addTable(Table table) {
        String query = "INSERT INTO tables (table_number, capacity) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, table.getTableNumber());
            pstmt.setInt(2, table.getCapacity());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteTable(int tableId) {
        String query = "DELETE FROM tables WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, tableId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
