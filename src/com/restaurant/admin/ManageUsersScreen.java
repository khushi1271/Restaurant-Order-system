package com.restaurant.admin;

import com.restaurant.dao.UserDAO;
import com.restaurant.model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ManageUsersScreen extends JFrame {
    private JTable usersTable;
    private DefaultTableModel tableModel;
    private UserDAO userDAO = new UserDAO();

    public ManageUsersScreen() {
        setTitle("User Management 👥 - Admin Dashboard");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(20, 40, 20, 40));
        
        JLabel title = new JLabel("All Registered Users 👥");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);
        
        JButton refreshBtn = new JButton("Refresh 🔄");
        styleHeaderButton(refreshBtn);
        refreshBtn.addActionListener(e -> loadUserData());
        header.add(refreshBtn, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // Table setup
        String[] columnNames = {"User ID", "Username", "Role", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0);
        usersTable = new JTable(tableModel);
        usersTable.setRowHeight(35);
        usersTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usersTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        loadUserData();

        JScrollPane scrollPane = new JScrollPane(usersTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        add(scrollPane, BorderLayout.CENTER);

        // Footer Actions
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 20));
        footer.setBackground(Color.WHITE);

        JButton deleteBtn = new JButton("❌ Delete User");
        JButton blockBtn = new JButton("🚫 Block User");
        
        styleFooterButton(deleteBtn, new Color(231, 76, 60));
        styleFooterButton(blockBtn, new Color(243, 156, 18));
        
        deleteBtn.addActionListener(e -> handleDelete());
        blockBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Block User feature is in Demo mode. No action taken."));
        
        footer.add(blockBtn);
        footer.add(deleteBtn);
        add(footer, BorderLayout.SOUTH);
    }

    private void loadUserData() {
        tableModel.setRowCount(0);
        List<User> users = userDAO.getAllUsers();
        for (User user : users) {
            tableModel.addRow(new Object[]{
                user.getId(),
                user.getUsername(),
                user.getRole().toUpperCase(),
                "Active"
            });
        }
    }

    private void handleDelete() {
        int row = usersTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a user to delete!");
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        String name = (String) tableModel.getValueAt(row, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete user " + name + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (userDAO.deleteUser(id)) {
                JOptionPane.showMessageDialog(this, "User deleted successfully!");
                loadUserData();
            } else {
                JOptionPane.showMessageDialog(this, "Error deleting user.");
            }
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
        btn.setPreferredSize(new Dimension(180, 45));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
