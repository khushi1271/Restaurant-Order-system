package com.restaurant.dao;

import com.restaurant.db.DatabaseConnection;
import com.restaurant.model.TableBooking;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TableBookingDAO {
    
    public List<Integer> getAvailableTableIds(String date, String time, int guests) {
        List<Integer> availableTables = new ArrayList<>();
        // Query for tables that have capacity >= guests AND are NOT in the bookings table for that date/time
        String query = "SELECT id FROM tables WHERE capacity >= ? AND id NOT IN (" +
                       "SELECT table_id FROM bookings WHERE date = ? AND time = ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, guests);
            pstmt.setString(2, date);
            pstmt.setString(3, time);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                availableTables.add(rs.getInt("id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return availableTables;
    }
    
    public int createBooking(TableBooking booking) {
        String query = "INSERT INTO bookings (user_id, table_id, date, time, people_count) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, booking.getUserId());
            pstmt.setInt(2, booking.getTableId());
            pstmt.setString(3, booking.getBookingDate());
            pstmt.setString(4, booking.getBookingTime());
            pstmt.setInt(5, booking.getGuests());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1); // Return generated Booking ID
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
    
    public List<TableBooking> getAllBookings() {
        List<TableBooking> bookings = new ArrayList<>();
        String query = "SELECT * FROM bookings ORDER BY id DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                bookings.add(new TableBooking(
                    rs.getInt("id"),
                    rs.getInt("table_id"),
                    rs.getInt("user_id"),
                    rs.getString("date"),
                    rs.getString("time"),
                    rs.getInt("people_count"),
                    "Confirmed"
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookings;
    }
}
