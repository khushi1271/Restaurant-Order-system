package com.restaurant.utils;

import com.restaurant.db.DatabaseConnection;
import com.restaurant.model.MenuItem;
import com.restaurant.dao.MenuDAO;

import java.util.ArrayList;
import java.util.List;

public class DatabaseSeeder {

    public static void seedMenu() {
        MenuDAO menuDAO = new MenuDAO();
        
        // Clear existing menu items to avoid duplicates
        try (java.sql.Connection conn = DatabaseConnection.getConnection();
             java.sql.Statement stmt = conn.createStatement()) {
            stmt.execute("DELETE FROM menu_items");
            stmt.execute("DELETE FROM sqlite_sequence WHERE name='menu_items'");
        } catch (Exception e) {
            e.printStackTrace();
        }

        String[] categories = {"Veg Delight", "Meat Lovers", "Cool Drinks", "Sweet Dish"};
        String[] vegNames = {
            "Paneer Tikka Masala", "Vegetable Biryani", "Special Paneer Butter Masala", "Chole Bhature Grand", 
            "Mix Vegetable Curry", "Palak Paneer", "Malai Kofta Deluxe", "Aloo Gobi Adraki",
            "Mushroom Masala", "Baingan Bharta Special", "Veg Jalfrezi", "Kadhai Paneer Royale",
            "Shahi Paneer", "Methi Matar Malai", "Dal Fry Special", "Hariyali Paneer Tikka",
            "Veg Manchurian", "Stuffed capsicum", "Jeera Aloo", "Navratan Korma"
        };
        
        String[] meatNames = {
            "Butter Chicken Classic", "Mutton Rogan Josh", "Chicken Dum Biryani", "Tandoori Chicken Full",
            "Seekh Kabab Deluxe", "Chicken Tikka Masala", "Mutton Rahra Special", "Fish Curry Coastal",
            "Chicken Korma Royale", "Egg Curry Masala", "Chicken Chettinad", "Keema Matar Special",
            "Chicken 65 Spicy", "Mutton Biryani Lucknowi", "Kadhai Chicken Special", "Afghani Chicken",
            "Chicken Lollipop Grand", "Mutton Seekh Kabab", "Butter Chicken Boneless", "Chicken Bhuna Masala"
        };

        String[] drinkNames = {
            "Mango Lassi", "Masala Soda", "Sweet Lassi", "Mojito Mint",
            "Cold Coffee", "Fresh Lime", "Strawberry Shake", "Chocolate Shake",
            "Blue Lagoon", "Iced Tea", "Pinacolada", "Apple Juice",
            "Orange Juice", "Watermelon Juice", "Hot Badam Milk", "Special Rose Milk",
            "Premium Kesu Milk", "Thandai Special", "Mineral Water", "Coke Chilled"
        };

        String[] sweetNames = {
            "Gulab Jamun with Rabri", "Rasmalai Premium", "Gajar Ka Halwa", "Kulfi Falooda",
            "Moong Dal Halwa", "Jalebi with Rabri", "Shahi Tukda Deluxe", "Rasgulla",
            "Sweet Curd", "Phirni Classic", "Malpua Premium", "Ice Cream Sundae",
            "Chocolate Brownie", "Kheer Premium", "Ladoo Motichoor", "Kaju Katli",
            "Paan Ice Cream", "Badam Halwa", "Fruit Custard", "Basundi Special"
        };

        String[][] allNames = {vegNames, meatNames, drinkNames, sweetNames};
        // Using all 6 premium assets to provide variety across 80 items
        String[] premiumAssets = {
            "veg_premium.png", "veg_delight.png", 
            "meat_premium.png", "meat_lovers.png", 
            "cool_drinks.png", "sweet_ending.png"
        };

        for (int i = 0; i < categories.length; i++) {
            String category = categories[i];
            String[] names = allNames[i];

            for (int j = 0; j < 20; j++) {
                String name = names[j];
                double price = 150 + (Math.random() * 500); 
                price = Math.round(price * 10.0) / 10.0;
                String description = "Authentic " + name + " prepared with fresh ingredients and special Indian spices. Highly recommended!";
                
                // Robust Image Selection
                String prefix = "";
                if (category.equals("Veg Delight")) prefix = "veg_";
                else if (category.equals("Meat Lovers")) prefix = "meat_";
                else if (category.equals("Cool Drinks")) prefix = "drink_";
                else if (category.equals("Sweet Dish")) prefix = "sweet_";
                
                String imagePath = prefix + (j + 1) + ".png";
                java.io.File imgFilePng = new java.io.File("images/" + imagePath);
                java.io.File imgFileJpg = new java.io.File("images/" + prefix + (j + 1) + ".jpg");
                
                if (imgFilePng.exists()) {
                    imagePath = prefix + (j + 1) + ".png";
                } else if (imgFileJpg.exists()) {
                    imagePath = prefix + (j + 1) + ".jpg";
                } else {
                    // Fallback to generic category image or premium assets
                    if (prefix.equals("veg_")) imagePath = "veg_premium.png";
                    else if (prefix.equals("meat_")) imagePath = "meat_premium.png";
                    else if (prefix.equals("drink_")) imagePath = "cool_drinks.png";
                    else imagePath = "sweet_ending.png";
                    System.out.println("⚠️ Image missing for " + name + ", using fallback: " + imagePath);
                }
                
                MenuItem item = new MenuItem(0, name, category, price, description, imagePath);
                System.out.println("✅ Seeding: " + name + " [" + category + "] -> " + imagePath);
                menuDAO.addMenuItem(item);
            }
        }
        System.out.println("✅ Successfully seeded 80 UNIQUE items into the database!");
    }

    public static void seedTables() {
        try (java.sql.Connection conn = DatabaseConnection.getConnection();
             java.sql.PreparedStatement pstmt = conn.prepareStatement("INSERT OR IGNORE INTO tables (table_number, capacity) VALUES (?, ?)")) {
            
            // Seed 10 tables with varying capacities
            int[][] tableData = {
                {1, 2}, {2, 2}, {3, 4}, {4, 4}, {5, 4}, 
                {6, 6}, {7, 6}, {8, 8}, {9, 10}, {10, 12}
            };
            
            for (int[] data : tableData) {
                pstmt.setInt(1, data[0]);
                pstmt.setInt(2, data[1]);
                pstmt.executeUpdate();
            }
            System.out.println("✅ Successfully seeded 10 tables into the database!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        seedMenu();
        seedTables();
    }
}
