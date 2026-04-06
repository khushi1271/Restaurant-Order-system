package com.restaurant.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Random;

public class OrderSuccessScreen extends JFrame {
    private String orderId;

    public OrderSuccessScreen(String payment, String address) {
        this.orderId = generateOrderId();
        
        setTitle("Order Successful! ✅ - Swadish Saffron");
        setSize(500, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // 1. TOP CONFIRMATION HEADER
        JPanel header = new JPanel(new GridBagLayout());
        header.setBackground(new Color(39, 174, 96));
        header.setBorder(new EmptyBorder(40, 20, 40, 20));
        
        JLabel iconLabel = new JLabel("✅");
        iconLabel.setFont(new Font("Segoe UI", Font.BOLD, 60));
        iconLabel.setForeground(Color.WHITE);
        
        JLabel title = new JLabel("Order Placed Successfully!");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        header.add(iconLabel, gbc);
        gbc.gridy = 1; 
        gbc.insets = new Insets(10, 0, 0, 0);
        header.add(title, gbc);
        add(header, BorderLayout.NORTH);

        // 2. CENTER CONTENT
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setBorder(new EmptyBorder(30, 40, 30, 40));
        mainContent.setBackground(Color.WHITE);

        // Order Info Cards
        mainContent.add(createInfoRow("Order ID:", orderId, true));
        mainContent.add(Box.createRigidArea(new Dimension(0, 15)));
        mainContent.add(createInfoRow("Estimated Time:", "30-45 Minutes ⏱️", false));
        mainContent.add(Box.createRigidArea(new Dimension(0, 15)));
        mainContent.add(createInfoRow("Payment Method:", payment, false));
        mainContent.add(Box.createRigidArea(new Dimension(0, 30)));

        // Live Tracking Section
        JLabel trackingTitle = new JLabel("Live Order Tracking 🚚");
        trackingTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        trackingTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainContent.add(trackingTitle);
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));

        // Progress Bar
        JProgressBar progressBar = new JProgressBar();
        progressBar.setValue(25);
        progressBar.setPreferredSize(new Dimension(400, 12));
        progressBar.setForeground(new Color(39, 174, 96));
        progressBar.setBackground(new Color(230, 230, 230));
        progressBar.setBorderPainted(false);
        mainContent.add(progressBar);
        mainContent.add(Box.createRigidArea(new Dimension(0, 10)));

        // Progress Labels
        JPanel progressLabels = new JPanel(new GridLayout(1, 4));
        progressLabels.setOpaque(false);
        progressLabels.add(createStatusLabel("Placed", true));
        progressLabels.add(createStatusLabel("Preparing", false));
        progressLabels.add(createStatusLabel("On Way", false));
        progressLabels.add(createStatusLabel("Delivered", false));
        mainContent.add(progressLabels);

        add(mainContent, BorderLayout.CENTER);

        // 3. FOOTER
        JPanel footer = new JPanel();
        footer.setBackground(Color.WHITE);
        footer.setBorder(new EmptyBorder(20, 40, 40, 40));
        
        JButton homeBtn = new JButton("Back to Home 🏠");
        homeBtn.setPreferredSize(new Dimension(200, 50));
        homeBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        homeBtn.setBackground(new Color(44, 62, 80));
        homeBtn.setForeground(Color.WHITE);
        homeBtn.setFocusPainted(false);
        homeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        homeBtn.addActionListener(e -> {
            dispose();
            new CustomerDashboardScreen().setVisible(true);
        });
        
        footer.add(homeBtn);
        add(footer, BorderLayout.SOUTH);
    }

    private JPanel createInfoRow(String labelText, String valueText, boolean isBoldValue) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        label.setForeground(Color.GRAY);
        
        JLabel value = new JLabel(valueText);
        value.setFont(new Font("Segoe UI", isBoldValue ? Font.BOLD : Font.PLAIN, 16));
        
        row.add(label, BorderLayout.WEST);
        row.add(value, BorderLayout.EAST);
        return row;
    }

    private JLabel createStatusLabel(String text, boolean isActive) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", isActive ? Font.BOLD : Font.PLAIN, 11));
        label.setForeground(isActive ? new Color(39, 174, 96) : Color.GRAY);
        return label;
    }

    private String generateOrderId() {
        Random rand = new Random();
        int num = 10000 + rand.nextInt(90000);
        return "#ORD-" + num;
    }
}
