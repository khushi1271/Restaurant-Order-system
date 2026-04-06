package com.restaurant.admin;

import com.restaurant.dao.TableDAO;
import com.restaurant.model.Table;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ManageTablesScreen extends JFrame {
    private JTable tablesTable;
    private DefaultTableModel tableModel;
    private TableDAO tableDAO = new TableDAO();

    public ManageTablesScreen() {
        setTitle("Manage Tables 🪑 - Admin Dashboard");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(20, 40, 20, 40));
        
        JLabel title = new JLabel("Table Management 🪑");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);
        
        JButton addBtn = new JButton("+ Add Table");
        styleHeaderButton(addBtn);
        addBtn.addActionListener(e -> showAddTableForm());
        header.add(addBtn, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // Table setup
        String[] columnNames = {"ID", "Table Number", "Capacity (People)"};
        tableModel = new DefaultTableModel(columnNames, 0);
        tablesTable = new JTable(tableModel);
        tablesTable.setRowHeight(35);
        tablesTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablesTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        loadTableData();

        JScrollPane scrollPane = new JScrollPane(tablesTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        add(scrollPane, BorderLayout.CENTER);

        // Footer Actions
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 20));
        footer.setBackground(Color.WHITE);

        JButton deleteBtn = new JButton("❌ Remove Table");
        styleFooterButton(deleteBtn, new Color(231, 76, 60));
        deleteBtn.addActionListener(e -> handleDelete());
        
        footer.add(deleteBtn);
        add(footer, BorderLayout.SOUTH);
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
        List<Table> tables = tableDAO.getAllTables();
        for (Table t : tables) {
            tableModel.addRow(new Object[]{
                t.getId(),
                t.getTableNumber(),
                t.getCapacity()
            });
        }
    }

    private void showAddTableForm() {
        JTextField numField = new JTextField();
        JTextField capField = new JTextField();
        
        JPanel form = new JPanel(new GridLayout(0, 1, 5, 5));
        form.add(new JLabel("Table Number:"));
        form.add(numField);
        form.add(new JLabel("Capacity (People):"));
        form.add(capField);

        int result = JOptionPane.showConfirmDialog(this, form, "Add New Table", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                int num = Integer.parseInt(numField.getText());
                int cap = Integer.parseInt(capField.getText());
                tableDAO.addTable(new Table(0, num, cap));
                loadTableData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
            }
        }
    }

    private void handleDelete() {
        int row = tablesTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a table to remove!");
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to remove this table?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (tableDAO.deleteTable(id)) {
                loadTableData();
            } else {
                JOptionPane.showMessageDialog(this, "Error removing table.");
            }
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
