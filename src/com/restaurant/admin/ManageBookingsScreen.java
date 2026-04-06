package com.restaurant.admin;

import com.restaurant.dao.TableBookingDAO;
import com.restaurant.model.TableBooking;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ManageBookingsScreen extends JFrame {
    private JTable bookingsTable;
    private DefaultTableModel tableModel;
    private TableBookingDAO bookingDAO = new TableBookingDAO();

    public ManageBookingsScreen() {
        setTitle("Manage Table Bookings - Admin Dashboard");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(20, 0, 20, 0));
        JLabel title = new JLabel("All Table Reservations");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title);
        add(header, BorderLayout.NORTH);

        // Table setup
        String[] columnNames = {"Booking ID", "User ID", "Table ID", "Date", "Time", "Guests", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0);
        bookingsTable = new JTable(tableModel);
        bookingsTable.setRowHeight(30);
        bookingsTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        loadBookings();

        JScrollPane scrollPane = new JScrollPane(bookingsTable);
        add(scrollPane, BorderLayout.CENTER);

        // Footer Actions
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 15));
        JButton refreshBtn = new JButton("Refresh 🔄");
        refreshBtn.addActionListener(e -> loadBookings());
        footer.add(refreshBtn);
        add(footer, BorderLayout.SOUTH);
    }

    private void loadBookings() {
        tableModel.setRowCount(0); // Clear table
        List<TableBooking> bookings = bookingDAO.getAllBookings();
        for (TableBooking b : bookings) {
            tableModel.addRow(new Object[]{
                b.getId(),
                b.getUserId(),
                b.getTableId(),
                b.getBookingDate(),
                b.getBookingTime(),
                b.getGuests(),
                b.getStatus()
            });
        }
    }
}
