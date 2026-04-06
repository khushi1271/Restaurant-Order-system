package com.restaurant.ui;

import com.restaurant.dao.OrderDAO;
import com.restaurant.model.Order;
import com.restaurant.model.OrderItem;
import com.restaurant.utils.CartManager;
import com.restaurant.utils.UserSession;
import com.restaurant.utils.BillGenerator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.List;

public class OrderHistoryScreen extends JFrame {
    private JPanel ordersPanel;
    private OrderDAO orderDAO = new OrderDAO();
    private UserSession userSession = UserSession.getInstance();

    public OrderHistoryScreen() {
        setTitle("Order History 📜 - Swadish Saffron");
        setSize(850, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(250, 250, 250));

        // 1. HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JLabel title = new JLabel("My Order History 📜");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);
        
        JButton backBtn = new JButton("← Back to Menu");
        styleHeaderButton(backBtn);
        backBtn.addActionListener(e -> dispose());
        header.add(backBtn, BorderLayout.EAST);
        
        add(header, BorderLayout.NORTH);

        // 2. MAIN CONTENT - SCROLLABLE LIST
        ordersPanel = new JPanel();
        ordersPanel.setLayout(new BoxLayout(ordersPanel, BoxLayout.Y_AXIS));
        ordersPanel.setBackground(new Color(250, 250, 250));
        ordersPanel.setBorder(new EmptyBorder(20, 40, 20, 40));
        
        loadOrders();

        JScrollPane scrollPane = new JScrollPane(ordersPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadOrders() {
        ordersPanel.removeAll();
        int userId = userSession.getCurrentUser().getId();
        List<Order> orders = orderDAO.getOrdersByUserId(userId);

        if (orders.isEmpty()) {
            showEmptyState();
        } else {
            for (Order order : orders) {
                ordersPanel.add(createOrderCard(order));
                ordersPanel.add(Box.createRigidArea(new Dimension(0, 20)));
            }
        }
        ordersPanel.revalidate();
        ordersPanel.repaint();
    }

    private void showEmptyState() {
        JPanel empty = new JPanel(new GridBagLayout());
        empty.setOpaque(false);
        JLabel msg = new JLabel("<html><center>No orders yet! 🍽️<br><font size='4' color='gray'>Add some delicious food from the menu.</font></center></html>");
        msg.setFont(new Font("Segoe UI", Font.BOLD, 22));
        empty.add(msg);
        ordersPanel.add(empty);
    }

    private JPanel createOrderCard(Order order) {
        JPanel card = new JPanel(new BorderLayout());
        card.setMaximumSize(new Dimension(750, 200));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(230, 230, 230), 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));

        // Left Part - Order Details
        JPanel details = new JPanel(new GridLayout(4, 1, 5, 5));
        details.setOpaque(false);
        
        JLabel idLabel = new JLabel("Order #" + order.getId());
        idLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        
        JLabel priceLabel = new JLabel("Total Amount: ₹" + String.format("%.2f", order.getTotalPrice()));
        priceLabel.setForeground(new Color(39, 174, 96));
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JLabel statusLabel = new JLabel("Status: " + order.getStatus().toUpperCase());
        styleStatusLabel(statusLabel, order.getStatus());

        details.add(idLabel);
        details.add(priceLabel);
        details.add(statusLabel);
        card.add(details, BorderLayout.WEST);

        // Right Part - Actions
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 30));
        actions.setOpaque(false);

        JButton reorderBtn = new JButton("🔁 Reorder");
        styleActionButton(reorderBtn, new Color(44, 62, 80));
        reorderBtn.addActionListener(e -> {
            CartManager cart = CartManager.getInstance();
            for (OrderItem item : order.getItems()) {
                cart.addItem(item.getMenuItem());
            }
            JOptionPane.showMessageDialog(this, "Order #"+order.getId()+" items added to your cart! 🛒");
            new CartScreen().setVisible(true);
            dispose();
        });

        JButton billBtn = new JButton("📄 Download Bill");
        styleActionButton(billBtn, new Color(231, 76, 60));
        billBtn.addActionListener(e -> {
            String file = BillGenerator.generateBill(order);
            if (file != null) {
                JOptionPane.showMessageDialog(this, "Bill Downloaded: " + file + " ✅", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        actions.add(reorderBtn);
        actions.add(billBtn);
        card.add(actions, BorderLayout.EAST);

        return card;
    }

    private void styleHeaderButton(JButton btn) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(231, 76, 60));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void styleActionButton(JButton btn, Color bg) {
        btn.setPreferredSize(new Dimension(150, 40));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void styleStatusLabel(JLabel label, String status) {
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        switch (status.toLowerCase()) {
            case "pending": label.setForeground(new Color(243, 156, 18)); break;
            case "preparing": label.setForeground(new Color(52, 152, 219)); break;
            case "out for delivery": label.setForeground(new Color(211, 84, 0)); break;
            case "delivered": label.setForeground(new Color(39, 174, 96)); break;
            default: label.setForeground(Color.DARK_GRAY);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new OrderHistoryScreen().setVisible(true));
    }
}
