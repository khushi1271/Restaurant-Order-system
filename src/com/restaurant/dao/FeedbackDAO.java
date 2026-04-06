package com.restaurant.dao;

import com.restaurant.db.DatabaseConnection;
import com.restaurant.model.Feedback;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeedbackDAO {
    
    public boolean submitFeedback(Feedback feedback) {
        String query = "INSERT INTO feedback (user_id, rating, comment) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, feedback.getUserId());
            pstmt.setInt(2, feedback.getRating());
            pstmt.setString(3, feedback.getComments());
            
            int result = pstmt.executeUpdate();
            if (result > 0) {
                System.out.println("\n--- [DEMO CONSOLE PRINT] ---");
                System.out.println("New Feedback Saved to DB!");
                System.out.println("User ID: " + feedback.getUserId());
                System.out.println("Rating: " + feedback.getRating() + " Stars");
                System.out.println("Comment: " + feedback.getComments());
                System.out.println("----------------------------\n");
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public List<Feedback> getAllFeedback() {
        List<Feedback> feedbacks = new ArrayList<>();
        String query = "SELECT * FROM feedback ORDER BY id DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                feedbacks.add(new Feedback(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getInt("rating"),
                    rs.getString("comment")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return feedbacks;
    }
}
