package com.restaurant.ui;

import com.restaurant.model.OrderItem;
import com.restaurant.model.Order;
import com.restaurant.utils.CartManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.List;

public class CheckoutScreen extends JFrame {
    private JTextArea addressArea;
    private JRadioButton cashBtn, cardBtn, upiBtn;
    private ButtonGroup paymentGroup;
    private CartManager cartManager = CartManager.getInstance();

    public CheckoutScreen() {
        setTitle("Checkout 🛒 - Swadish Saffron");
        setSize(500, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // 1. HEADER
        JPanel header = new JPanel();
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(20, 0, 20, 0));
        JLabel title = new JLabel("Finalize Your Order ✨");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title);
        add(header, BorderLayout.NORTH);

        // 2. MAIN CONTENT
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setBorder(new EmptyBorder(25, 30, 25, 30));
        mainContent.setBackground(Color.WHITE);

        // Order Summary Section
        mainContent.add(createSectionTitle("Order Summary 📋"));
        mainContent.add(createSummaryPanel());
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));

        // Address Section
        mainContent.add(createSectionTitle("Delivery Address 🏠"));
        addressArea = new JTextArea(4, 20);
        addressArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        addressArea.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1, true),
            new EmptyBorder(10, 10, 10, 10)
        ));
        mainContent.add(addressArea);
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));

        // Payment Section
        mainContent.add(createSectionTitle("Payment Method 💳"));
        JPanel paymentPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        paymentPanel.setOpaque(false);
        
        cashBtn = new JRadioButton("Cash");
        cardBtn = new JRadioButton("Card");
        upiBtn = new JRadioButton("UPI");
        
        styleRadio(cashBtn);
        styleRadio(cardBtn);
        styleRadio(upiBtn);
        
        paymentGroup = new ButtonGroup();
        paymentGroup.add(cashBtn);
        paymentGroup.add(cardBtn);
        paymentGroup.add(upiBtn);
        
        paymentPanel.add(cashBtn);
        paymentPanel.add(cardBtn);
        paymentPanel.add(upiBtn);
        mainContent.add(paymentPanel);

        JScrollPane mainScroll = new JScrollPane(mainContent);
        mainScroll.setBorder(null);
        add(mainScroll, BorderLayout.CENTER);

        // 3. FOOTER
        JPanel footer = new JPanel(new BorderLayout(0, 15));
        footer.setBackground(Color.WHITE);
        footer.setBorder(new EmptyBorder(20, 30, 30, 30));
        
        JPanel totalPanel = new JPanel(new BorderLayout());
        totalPanel.setOpaque(false);
        JLabel totalText = new JLabel("Grand Total:");
        totalText.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        JLabel totalAmt = new JLabel("₹" + String.format("%.2f", cartManager.getTotalPrice()));
        totalAmt.setFont(new Font("Segoe UI", Font.BOLD, 24));
        totalAmt.setForeground(new Color(39, 174, 96));
        totalPanel.add(totalText, BorderLayout.WEST);
        totalPanel.add(totalAmt, BorderLayout.EAST);
        
        JButton placeOrderBtn = new JButton("Place Order ✅");
        placeOrderBtn.setPreferredSize(new Dimension(0, 55));
        placeOrderBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        placeOrderBtn.setBackground(new Color(44, 62, 80));
        placeOrderBtn.setForeground(Color.WHITE);
        placeOrderBtn.setFocusPainted(false);
        placeOrderBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        placeOrderBtn.addActionListener(e -> processOrder());

        footer.add(totalPanel, BorderLayout.NORTH);
        footer.add(placeOrderBtn, BorderLayout.SOUTH);
        add(footer, BorderLayout.SOUTH);
    }

    private JLabel createSectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setBorder(new EmptyBorder(0, 0, 10, 0));
        return label;
    }

    private JPanel createSummaryPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(248, 249, 250));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        List<OrderItem> items = cartManager.getCartItems();
        for (OrderItem item : items) {
            JPanel itemRow = new JPanel(new BorderLayout());
            itemRow.setOpaque(false);
            JLabel name = new JLabel(item.getMenuItem().getName() + " x" + item.getQuantity());
            JLabel price = new JLabel("₹" + (item.getMenuItem().getPrice() * item.getQuantity()));
            itemRow.add(name, BorderLayout.WEST);
            itemRow.add(price, BorderLayout.EAST);
            panel.add(itemRow);
            panel.add(Box.createRigidArea(new Dimension(0, 5)));
        }
        return panel;
    }

    private void styleRadio(JRadioButton btn) {
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setBackground(Color.WHITE);
        btn.setFocusPainted(false);
    }

    private void processOrder() {
        String address = addressArea.getText().trim();
        String payment = getSelectedPayment();

        if (address.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Address empty → Error", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (payment == null) {
            JOptionPane.showMessageDialog(this, "⚠️ Payment not selected → Error", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Success Flow
        Order order = new Order(
            0,
            com.restaurant.utils.UserSession.getInstance().getCurrentUser().getId(),
            cartManager.getTotalPrice(),
            "pending",
            address,
            payment
        );
        order.setItems(new java.util.ArrayList<>(cartManager.getCartItems()));
        
        new com.restaurant.dao.OrderDAO().placeOrder(order);
        
        new OrderSuccessScreen(payment, address).setVisible(true);
        
        cartManager.clearCart();
        this.dispose();
    }

    private String getSelectedPayment() {
        if (cashBtn.isSelected()) return "Cash";
        if (cardBtn.isSelected()) return "Card";
        if (upiBtn.isSelected()) return "UPI";
        return null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CheckoutScreen().setVisible(true));
    }
}
