package com.restaurant.admin;

import com.restaurant.dao.MenuDAO;
import com.restaurant.model.MenuItem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ManageMenuScreen extends JFrame {
    private JTable menuTable;
    private DefaultTableModel tableModel;
    private MenuDAO menuDAO = new MenuDAO();

    public ManageMenuScreen() {
        setTitle("Manage Menu 🍱 - Admin Dashboard");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(20, 40, 20, 40));
        
        JLabel title = new JLabel("Menu Management 🍔");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);
        
        JButton addBtn = new JButton("+ Add New Item");
        styleHeaderButton(addBtn);
        addBtn.addActionListener(e -> showItemForm(null));
        header.add(addBtn, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // Table setup
        String[] columnNames = {"ID", "Name", "Category", "Price (₹)", "Description"};
        tableModel = new DefaultTableModel(columnNames, 0);
        menuTable = new JTable(tableModel);
        menuTable.setRowHeight(35);
        menuTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        menuTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        loadMenuData();

        JScrollPane scrollPane = new JScrollPane(menuTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        add(scrollPane, BorderLayout.CENTER);

        // Footer Actions
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        footer.setBackground(Color.WHITE);
        
        JButton editBtn = new JButton("✏️ Edit Selected");
        JButton deleteBtn = new JButton("❌ Delete Selected");
        
        styleFooterButton(editBtn, new Color(52, 152, 219));
        styleFooterButton(deleteBtn, new Color(231, 76, 60));
        
        editBtn.addActionListener(e -> handleEdit());
        deleteBtn.addActionListener(e -> handleDelete());
        
        footer.add(editBtn);
        footer.add(deleteBtn);
        add(footer, BorderLayout.SOUTH);
    }

    private void loadMenuData() {
        tableModel.setRowCount(0);
        List<MenuItem> items = menuDAO.getAllMenuItems();
        for (MenuItem item : items) {
            tableModel.addRow(new Object[]{
                item.getId(),
                item.getName(),
                item.getCategory(),
                item.getPrice(),
                item.getDescription()
            });
        }
    }

    private void showItemForm(MenuItem existingItem) {
        JTextField nameField = new JTextField(existingItem != null ? existingItem.getName() : "");
        JTextField catField = new JTextField(existingItem != null ? existingItem.getCategory() : "");
        JTextField priceField = new JTextField(existingItem != null ? String.valueOf(existingItem.getPrice()) : "");
        JTextArea descArea = new JTextArea(existingItem != null ? existingItem.getDescription() : "", 3, 20);
        JTextField imageField = new JTextField(existingItem != null ? existingItem.getImagePath() : "");
        
        JPanel form = new JPanel(new GridLayout(0, 1, 5, 5));
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Category:"));
        form.add(catField);
        form.add(new JLabel("Price:"));
        form.add(priceField);
        form.add(new JLabel("Description:"));
        form.add(new JScrollPane(descArea));
        form.add(new JLabel("Image File Name (e.g. veg_1.png):"));
        form.add(imageField);

        int result = JOptionPane.showConfirmDialog(this, form, (existingItem == null ? "Add New Item" : "Edit Item"), JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText();
                String cat = catField.getText();
                double price = Double.parseDouble(priceField.getText());
                String desc = descArea.getText();
                String imagePath = imageField.getText().trim();
                
                if (imagePath.isEmpty()) {
                    imagePath = "veg_1.png"; // Default fallback
                }
                
                MenuItem item = new MenuItem(existingItem != null ? existingItem.getId() : 0, name, cat, price, desc, imagePath);
                
                if (existingItem == null) {
                    menuDAO.addMenuItem(item);
                } else {
                    menuDAO.updateMenuItem(item);
                }
                loadMenuData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error in input! Check prices.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleEdit() {
        int row = menuTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an item to edit!");
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        List<MenuItem> items = menuDAO.getAllMenuItems();
        for (MenuItem item : items) {
            if (item.getId() == id) {
                showItemForm(item);
                return;
            }
        }
    }

    private void handleDelete() {
        int row = menuTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an item to delete!");
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this item?", "Confirm delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            menuDAO.deleteMenuItem(id);
            loadMenuData();
        }
    }

    private void styleHeaderButton(JButton btn) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(new Color(46, 204, 113));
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
