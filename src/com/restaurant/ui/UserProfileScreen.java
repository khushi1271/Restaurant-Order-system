package com.restaurant.ui;

import com.restaurant.dao.OrderDAO;
import com.restaurant.model.Order;
import com.restaurant.model.OrderItem;
import com.restaurant.model.User;
import com.restaurant.utils.CartManager;
import com.restaurant.utils.UserSession;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

public class UserProfileScreen extends JFrame {
    public UserProfileScreen() {
        setTitle("User Profile - Swadish Saffron");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        User user = UserSession.getInstance().getCurrentUser();
        String username = user != null ? user.getUsername() : "Guest";

        // 1. Header
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel title = new JLabel(username.toUpperCase() + "'s Profile");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitle = new JLabel("Your activity summary");
        subtitle.setForeground(new Color(200, 200, 200));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(title);
        header.add(subtitle);
        add(header, BorderLayout.NORTH);

        // 2. Content Area
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(new Color(250, 250, 250));
        content.setBorder(new EmptyBorder(20, 30, 20, 30));

        // --- Cart Section ---
        JPanel cartSection = createSectionPanel("Currently In Your Cart");
        List<OrderItem> cartItems = CartManager.getInstance().getCartItems();
        if (cartItems.isEmpty()) {
            cartSection.add(createItemLabel("- Cart is empty"));
        } else {
            for (OrderItem item : cartItems) {
                cartSection.add(createItemLabel("• " + item.getMenuItem().getName() + " (x" + item.getQuantity() + ")"));
            }
        }
        content.add(cartSection);
        content.add(Box.createRigidArea(new Dimension(0, 25)));

        // --- Past Orders Section ---
        JPanel orderSection = createSectionPanel("Your Past Ordered Foods");
        List<Order> history = new OrderDAO().getOrdersByUserId(user != null ? user.getId() : 0);
        if (history.isEmpty()) {
            orderSection.add(createItemLabel("- No orders placed yet"));
        } else {
            Set<String> orderedItems = new HashSet<>();
            for (Order o : history) {
                for (OrderItem oi : o.getItems()) {
                    orderedItems.add(oi.getMenuItem().getName());
                }
            }
            if (orderedItems.isEmpty()) {
                orderSection.add(createItemLabel("- No food items found in orders"));
            } else {
                for (String itemName : orderedItems) {
                    orderSection.add(createItemLabel("• " + itemName));
                }
            }
        }
        content.add(orderSection);

        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);

        // 3. Footer
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(new EmptyBorder(10, 0, 10, 0));
        
        JButton closeBtn = new JButton("Close Profile");
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        closeBtn.setBackground(new Color(231, 76, 60));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.setPreferredSize(new Dimension(150, 40));
        closeBtn.addActionListener(e -> dispose());
        bottom.add(closeBtn);
        
        add(bottom, BorderLayout.SOUTH);
    }

    private JPanel createSectionPanel(String titleText) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            new EmptyBorder(15, 15, 15, 15)
        ));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel title = new JLabel(titleText);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(new Color(52, 73, 94));
        panel.add(title);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        return panel;
    }

    private JLabel createItemLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        label.setBorder(new EmptyBorder(3, 10, 3, 0));
        return label;
    }
}
