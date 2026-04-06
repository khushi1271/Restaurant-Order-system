package com.restaurant.admin;

import com.restaurant.dao.OrderDAO;
import com.restaurant.model.Order;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ManageOrdersScreen extends JFrame {
    private JTable ordersTable;
    private DefaultTableModel tableModel;
    private OrderDAO orderDAO = new OrderDAO();

    public ManageOrdersScreen() {
        setTitle("Manage Orders 📜 - Admin Dashboard");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 246, 250));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(25, 40, 25, 40));
        
        JLabel title = new JLabel("Order Management 📋");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);
        
        JButton refreshBtn = new JButton("Refresh 🔄");
        styleHeaderButton(refreshBtn);
        refreshBtn.addActionListener(e -> loadOrderData());
        header.add(refreshBtn, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // Table setup
        String[] columnNames = {"Order ID", "User ID", "Amount (₹)", "Status", "Payment", "Address"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        ordersTable = new JTable(tableModel);
        ordersTable.setRowHeight(40);
        ordersTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        ordersTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        loadOrderData();

        JScrollPane scrollPane = new JScrollPane(ordersTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        add(scrollPane, BorderLayout.CENTER);

        // Footer Actions
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 20));
        footer.setBackground(new Color(245, 246, 250));

        JLabel statusLabel = new JLabel("Update Status:");
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        String[] statuses = {"pending", "preparing", "out for delivery", "delivered"};
        JComboBox<String> statusCombo = new JComboBox<>(statuses);
        statusCombo.setPreferredSize(new Dimension(150, 40));

        JButton updateBtn = new JButton("Update Status ✅");
        styleFooterButton(updateBtn, new Color(52, 152, 219));
        updateBtn.addActionListener(e -> handleStatusUpdate(statusCombo.getSelectedItem().toString()));

        footer.add(statusLabel);
        footer.add(statusCombo);
        footer.add(updateBtn);
        add(footer, BorderLayout.SOUTH);
    }

    private void loadOrderData() {
        tableModel.setRowCount(0);
        List<Order> orders = orderDAO.getAllOrders();
        for (Order order : orders) {
            tableModel.addRow(new Object[]{
                order.getId(),
                order.getUserId(),
                order.getTotalPrice(),
                order.getStatus().toUpperCase(),
                order.getPaymentMethod(),
                order.getDeliveryAddress()
            });
        }
    }

    private void handleStatusUpdate(String newStatus) {
        int row = ordersTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an order to update status!");
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        if (orderDAO.updateOrderStatus(id, newStatus)) {
            JOptionPane.showMessageDialog(this, "Order #"+id+" status updated to "+newStatus+"!");
            loadOrderData();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update status.");
        }
    }

    private void styleHeaderButton(JButton btn) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(new Color(52, 152, 219));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void styleFooterButton(JButton btn, Color bg) {
        btn.setPreferredSize(new Dimension(200, 45));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
