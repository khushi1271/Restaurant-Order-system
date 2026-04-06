package com.restaurant.admin;

import com.restaurant.dao.OrderDAO;
import com.restaurant.utils.UserSession;
import com.restaurant.ui.LoginScreen;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class AdminDashboard extends JFrame {
    private OrderDAO orderDAO = new OrderDAO();

    public AdminDashboard() {
        setTitle("Admin Dashboard 📊 - Swadish Saffron");
        setSize(1000, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 246, 250));

        // 1. TOP HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(20, 40, 20, 40));
        
        JLabel title = new JLabel("Restaurant Administration 👨💼");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);
        
        JButton logoutBtn = new JButton("Logout 🚪");
        styleHeaderButton(logoutBtn);
        logoutBtn.addActionListener(e -> {
            dispose();
            UserSession.getInstance().logout();
            new LoginScreen().setVisible(true);
        });
        header.add(logoutBtn, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // 2. MAIN CONTENT - SCROLLABLE
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setBackground(new Color(245, 246, 250));
        mainContent.setBorder(new EmptyBorder(30, 40, 30, 40));

        // Stats Cards Row
        mainContent.add(createStatsRow());
        mainContent.add(Box.createRigidArea(new Dimension(0, 30)));

        // Charts Section (Dummy Peak Hours)
        mainContent.add(createChartSection());
        mainContent.add(Box.createRigidArea(new Dimension(0, 30)));

        // Quick Navigation Section
        mainContent.add(createNavigationSection());

        JScrollPane scrollPane = new JScrollPane(mainContent);
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createStatsRow() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 20, 0));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(1000, 150));

        panel.add(createStatCard("Total Orders", String.valueOf(orderDAO.getTotalOrdersCount()), new Color(52, 152, 219)));
        panel.add(createStatCard("Total Revenue", "₹" + String.format("%.2f", orderDAO.getTotalRevenue()), new Color(46, 204, 113)));
        panel.add(createStatCard("Active Tables", "8/10", new Color(155, 89, 182)));

        return panel;
    }

    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new LineBorder(new Color(230, 230, 230), 1, true));
        
        JPanel accent = new JPanel();
        accent.setBackground(color);
        accent.setPreferredSize(new Dimension(5, 0));
        card.add(accent, BorderLayout.WEST);

        JPanel content = new JPanel(new GridLayout(2, 1));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(15, 20, 15, 20));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setForeground(Color.GRAY);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        
        content.add(titleLabel);
        content.add(valueLabel);
        card.add(content, BorderLayout.CENTER);

        return card;
    }

    private JPanel createChartSection() {
        JPanel chartPanel = new JPanel(new BorderLayout());
        chartPanel.setBackground(Color.WHITE);
        chartPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(230, 230, 230), 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        chartPanel.setMaximumSize(new Dimension(1000, 300));

        JLabel title = new JLabel("Peak Hours Distribution 📉 (Hourly Intensity)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        chartPanel.add(title, BorderLayout.NORTH);

        // Dummy Bars for Visual
        JPanel bars = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 30));
        bars.setOpaque(false);
        int[] data = {30, 60, 40, 90, 120, 80, 50, 100};
        String[] labels = {"12pm", "1pm", "2pm", "7pm", "8pm", "9pm", "10pm", "11pm"};
        
        for (int i = 0; i < data.length; i++) {
            JPanel barContainer = new JPanel(new BorderLayout());
            barContainer.setOpaque(false);
            
            JPanel bar = new JPanel();
            bar.setBackground(new Color(52, 152, 219));
            bar.setPreferredSize(new Dimension(40, data[i]));
            
            JLabel label = new JLabel(labels[i], SwingConstants.CENTER);
            label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            
            barContainer.add(bar, BorderLayout.SOUTH);
            barContainer.add(label, BorderLayout.NORTH);
            bars.add(barContainer);
        }
        chartPanel.add(bars, BorderLayout.CENTER);

        return chartPanel;
    }

    private JPanel createNavigationSection() {
        JPanel navPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        navPanel.setOpaque(false);
        navPanel.setMaximumSize(new Dimension(1000, 200));

        navPanel.add(createNavButton("Manage Menu 🍱", e -> new ManageMenuScreen().setVisible(true)));
        navPanel.add(createNavButton("Manage Orders 📜", e -> new ManageOrdersScreen().setVisible(true)));
        navPanel.add(createNavButton("Manage Tables 🪑", e -> new ManageTablesScreen().setVisible(true)));
        navPanel.add(createNavButton("Manage Bookings 📅", e -> new ManageBookingsScreen().setVisible(true)));
        navPanel.add(createNavButton("User Management 👥", e -> new ManageUsersScreen().setVisible(true)));

        return navPanel;
    }

    private JButton createNavButton(String text, java.awt.event.ActionListener listener) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(new Color(44, 62, 80));
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(0, 60));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(listener);
        return btn;
    }

    private void styleHeaderButton(JButton btn) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(231, 76, 60));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
