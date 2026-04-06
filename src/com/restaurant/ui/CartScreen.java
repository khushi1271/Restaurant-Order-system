package com.restaurant.ui;

import com.restaurant.model.OrderItem;
import com.restaurant.utils.CartManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.List;

public class CartScreen extends JFrame {
    private JPanel cartItemsPanel;
    private JLabel totalLabel;
    private CartManager cartManager = CartManager.getInstance();

    public CartScreen() {
        setTitle("Your Shopping Cart 🛒 - Swadish Saffron");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(250, 250, 250));

        // 1. TOP HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JLabel title = new JLabel("My Cart 🛒");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);
        
        JButton closeBtn = new JButton("Keep Shopping →");
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setBackground(new Color(231, 76, 60));
        closeBtn.setBorderPainted(false);
        closeBtn.setFocusPainted(false);
        closeBtn.addActionListener(e -> dispose());
        header.add(closeBtn, BorderLayout.EAST);
        
        add(header, BorderLayout.NORTH);

        // 2. CENTER - ITEMS LIST
        cartItemsPanel = new JPanel();
        cartItemsPanel.setLayout(new BoxLayout(cartItemsPanel, BoxLayout.Y_AXIS));
        cartItemsPanel.setBackground(new Color(250, 250, 250));
        
        JScrollPane scrollPane = new JScrollPane(cartItemsPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        // 3. BOTTOM - SUMMARY & ACTION
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Color.WHITE);
        footer.setBorder(new EmptyBorder(30, 40, 30, 40));
        
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        totalPanel.setOpaque(false);
        
        JLabel tTitle = new JLabel("Total Amount:");
        tTitle.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        
        totalLabel = new JLabel("₹" + cartManager.getTotalPrice());
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        totalLabel.setForeground(new Color(39, 174, 96));
        
        totalPanel.add(tTitle);
        totalPanel.add(totalLabel);
        
        JButton placeOrderBtn = new JButton("Place Order Now ✨");
        placeOrderBtn.setPreferredSize(new Dimension(250, 55));
        placeOrderBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        placeOrderBtn.setBackground(new Color(44, 62, 80));
        placeOrderBtn.setForeground(Color.WHITE);
        placeOrderBtn.setFocusPainted(false);
        placeOrderBtn.addActionListener(e -> placeOrder());
        
        footer.add(totalPanel, BorderLayout.NORTH);
        footer.add(placeOrderBtn, BorderLayout.SOUTH);
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(230, 230, 230)));
        add(footer, BorderLayout.SOUTH);

        refreshCart();
    }

    private void refreshCart() {
        cartItemsPanel.removeAll();
        List<OrderItem> items = cartManager.getCartItems();
        
        if (items.isEmpty()) {
            showEmptyState();
        } else {
            for (OrderItem item : items) {
                cartItemsPanel.add(createCartItemRow(item));
                cartItemsPanel.add(Box.createRigidArea(new Dimension(0, 15)));
            }
        }
        
        totalLabel.setText("₹" + String.format("%.2f", cartManager.getTotalPrice()));
        cartItemsPanel.revalidate();
        cartItemsPanel.repaint();
    }

    private void showEmptyState() {
        JPanel empty = new JPanel(new GridBagLayout());
        empty.setOpaque(false);
        JLabel msg = new JLabel("<html><center>Your cart is empty!<br><font size='4' color='gray'>Add some delicious food from the menu.</font></center></html>");
        msg.setFont(new Font("Segoe UI", Font.BOLD, 20));
        empty.add(msg);
        cartItemsPanel.add(empty);
    }

    private JPanel createCartItemRow(OrderItem item) {
        JPanel row = new JPanel(new BorderLayout(20, 0));
        row.setMaximumSize(new Dimension(820, 120));
        row.setBackground(Color.WHITE);
        row.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(240, 240, 240), 1, true),
            new EmptyBorder(15, 15, 15, 15)
        ));

        // Image
        JLabel imgLabel = new JLabel();
        try {
            ImageIcon icon = new ImageIcon("images/" + item.getMenuItem().getImagePath());
            Image img = icon.getImage().getScaledInstance(90, 70, Image.SCALE_SMOOTH);
            imgLabel.setIcon(new ImageIcon(img));
        } catch (Exception e) {}
        row.add(imgLabel, BorderLayout.WEST);

        // Details
        JPanel details = new JPanel(new GridLayout(2, 1));
        details.setOpaque(false);
        JLabel name = new JLabel(item.getMenuItem().getName());
        name.setFont(new Font("Segoe UI", Font.BOLD, 16));
        JLabel price = new JLabel("Unit Price: ₹" + item.getMenuItem().getPrice());
        price.setForeground(Color.GRAY);
        details.add(name);
        details.add(price);
        row.add(details, BorderLayout.CENTER);

        // Controls
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 20));
        controls.setOpaque(false);

        JButton minusBtn = new JButton("-");
        JButton plusBtn = new JButton("+");
        JLabel qtyLabel = new JLabel(String.valueOf(item.getQuantity()));
        qtyLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        styleButton(minusBtn);
        styleButton(plusBtn);

        minusBtn.addActionListener(e -> {
            cartManager.updateQuantity(item, -1);
            refreshCart();
        });
        plusBtn.addActionListener(e -> {
            cartManager.updateQuantity(item, 1);
            refreshCart();
        });

        JButton removeBtn = new JButton("Remove ❌");
        removeBtn.setForeground(new Color(231, 76, 60));
        removeBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        removeBtn.setBorderPainted(false);
        removeBtn.setContentAreaFilled(false);
        removeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        removeBtn.addActionListener(e -> {
            cartManager.removeItem(item);
            refreshCart();
        });

        controls.add(minusBtn);
        controls.add(qtyLabel);
        controls.add(plusBtn);
        controls.add(Box.createRigidArea(new Dimension(10, 0)));
        controls.add(removeBtn);

        row.add(controls, BorderLayout.EAST);

        return row;
    }

    private void styleButton(JButton btn) {
        btn.setPreferredSize(new Dimension(35, 35));
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setBackground(Color.WHITE);
        btn.setBorder(new LineBorder(Color.LIGHT_GRAY, 1));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void placeOrder() {
        if (cartManager.getCartItems().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Empty Cart! 🛒", "Wait!", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Open Checkout Screen instead of direct confirmation
        new CheckoutScreen().setVisible(true);
        this.dispose();
    }

    public static void main(String[] args) {
        // Test mode
        SwingUtilities.invokeLater(() -> new CartScreen().setVisible(true));
    }
}
