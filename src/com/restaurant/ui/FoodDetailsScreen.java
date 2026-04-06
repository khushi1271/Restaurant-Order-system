package com.restaurant.ui;

import javax.swing.*;
import java.awt.*;

public class FoodDetailsScreen extends JFrame {
    public FoodDetailsScreen() {
        setTitle("Food Details");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel label = new JLabel("Food Details Page", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        add(label, BorderLayout.NORTH);

        // TODO: Implement Food Details logic according to blueprint
    }
}
