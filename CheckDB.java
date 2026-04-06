import java.sql.*;

public class CheckDB {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:restaurant.db";
        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id, name, category, image_path FROM menu_items ORDER BY id ASC LIMIT 20")) {
            
            System.out.println("ID | Name                      | Category        | Image Path");
            System.out.println("-------------------------------------------------------------");
            while (rs.next()) {
                System.out.printf("%2d | %-25s | %-15s | %-20s%n", 
                    rs.getInt("id"),
                    rs.getString("name"), 
                    rs.getString("category"), 
                    rs.getString("image_path"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
