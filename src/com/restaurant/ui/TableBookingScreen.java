package com.restaurant.ui;

import com.restaurant.dao.TableBookingDAO;
import com.restaurant.model.TableBooking;
import com.restaurant.utils.UserSession;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.Random;

public class TableBookingScreen extends JFrame {
    private JTextField dateField;
    private JComboBox<String> timeBox;
    private JComboBox<Integer> guestBox;
    private TableBookingDAO bookingDAO = new TableBookingDAO();

    public TableBookingScreen() {
        setTitle("Book a Table 🪑 - Swadish Saffron");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // 1. HEADER
        JPanel header = new JPanel();
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(25, 0, 25, 0));
        JLabel title = new JLabel("Reserve Your Table 🍷");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        header.add(title);
        add(header, BorderLayout.NORTH);

        // 2. MAIN CONTENT
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new GridBagLayout());
        mainContent.setBorder(new EmptyBorder(30, 40, 30, 40));
        mainContent.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.gridx = 0;

        // Date
        mainContent.add(createLabel("Select Date 📅 (YYYY-MM-DD):"), gbc);
        dateField = new JTextField("2026-04-06", 15);
        styleField(dateField);
        gbc.gridy = 1;
        mainContent.add(dateField, gbc);

        // Time
        gbc.gridy = 2;
        mainContent.add(createLabel("Select Time ⏰:"), gbc);
        String[] times = {"12:00 PM", "01:00 PM", "02:00 PM", "07:00 PM", "08:00 PM", "09:00 PM", "10:00 PM"};
        timeBox = new JComboBox<>(times);
        styleCombo(timeBox);
        gbc.gridy = 3;
        mainContent.add(timeBox, gbc);

        // Guests
        gbc.gridy = 4;
        mainContent.add(createLabel("Number of People 👨👩👧:"), gbc);
        Integer[] guestCounts = {1, 2, 4, 6, 8, 10, 12};
        guestBox = new JComboBox<>(guestCounts);
        styleCombo(guestBox);
        gbc.gridy = 5;
        mainContent.add(guestBox, gbc);

        add(mainContent, BorderLayout.CENTER);

        // 3. FOOTER
        JPanel footer = new JPanel();
        footer.setBackground(Color.WHITE);
        footer.setBorder(new EmptyBorder(0, 0, 40, 0));
        
        JButton bookBtn = new JButton("Check Availability & Book 🔍");
        bookBtn.setPreferredSize(new Dimension(300, 55));
        bookBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        bookBtn.setBackground(new Color(44, 62, 80));
        bookBtn.setForeground(Color.WHITE);
        bookBtn.setFocusPainted(false);
        bookBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bookBtn.addActionListener(e -> performBooking());
        
        footer.add(bookBtn);
        add(footer, BorderLayout.SOUTH);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return label;
    }

    private void styleField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        field.setPreferredSize(new Dimension(0, 40));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(5, 10, 5, 10)
        ));
    }

    private void styleCombo(JComboBox<?> combo) {
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        combo.setPreferredSize(new Dimension(0, 40));
        combo.setBackground(Color.WHITE);
    }

    private void performBooking() {
        String date = dateField.getText().trim();
        String time = (String) timeBox.getSelectedItem();
        int guests = (Integer) guestBox.getSelectedItem();
        int userId = UserSession.getInstance().getCurrentUser().getId();

        if (date.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid date! 📅", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Availability Check
        List<Integer> tables = bookingDAO.getAvailableTableIds(date, time, guests);
        
        if (tables.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Sorry! No tables available for " + guests + " people at " + time + " on " + date + " ❌", "No Availability", JOptionPane.WARNING_MESSAGE);
        } else {
            int tableId = tables.get(0); // Pick the first available table
            
            TableBooking booking = new TableBooking(0, tableId, userId, date, time, guests, "Confirmed");
            int bookingId = bookingDAO.createBooking(booking);
            
            if (bookingId != -1) {
                String successMsg = String.format(
                    "Table Booked Successfully! ✅\n\nBooking ID: #BK-%d\nTable Number: %d\nDate: %s\nTime: %s\nGuests: %d",
                    bookingId, tableId, date, time, guests
                );
                JOptionPane.showMessageDialog(this, successMsg, "Booking Confirmed! 🎉", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to create booking. Please try again.", "Error ❌", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TableBookingScreen().setVisible(true));
    }
}
